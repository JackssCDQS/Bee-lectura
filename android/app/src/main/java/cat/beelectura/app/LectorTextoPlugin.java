package cat.beelectura.app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Base64;

import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

/** Lee el texto de una foto en el propio dispositivo (Google ML Kit, sin internet). */
@CapacitorPlugin(name = "LectorTexto")
public class LectorTextoPlugin extends Plugin {

    private TextRecognizer reconocedor;

    @PluginMethod
    public void leer(PluginCall call) {
        String b64 = call.getString("imagen");
        if (b64 == null || b64.isEmpty()) {
            call.reject("Falta la imagen");
            return;
        }
        Bitmap bmp;
        try {
            byte[] bytes = Base64.decode(b64, Base64.DEFAULT);
            bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        } catch (IllegalArgumentException e) {
            call.reject("Imagen no válida");
            return;
        }
        if (bmp == null) {
            call.reject("Imagen no válida");
            return;
        }
        if (reconocedor == null) {
            reconocedor = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        }
        reconocedor.process(InputImage.fromBitmap(bmp, 0))
            .addOnSuccessListener(resultado -> {
                JSArray bloques = new JSArray();
                for (Text.TextBlock bloque : resultado.getTextBlocks()) {
                    StringBuilder sb = new StringBuilder();
                    for (Text.Line linea : bloque.getLines()) {
                        if (sb.length() > 0) sb.append('\n');
                        sb.append(linea.getText());
                    }
                    JSObject o = new JSObject();
                    o.put("texto", sb.toString());
                    Rect r = bloque.getBoundingBox();
                    if (r != null) {
                        o.put("x", r.left);
                        o.put("y", r.top);
                        o.put("w", r.width());
                        o.put("h", r.height());
                    }
                    bloques.put(o);
                }
                JSObject ret = new JSObject();
                ret.put("texto", resultado.getText());
                ret.put("bloques", bloques);
                call.resolve(ret);
            })
            .addOnFailureListener(e -> call.reject("No se ha podido leer: " + e.getMessage()));
    }
}
