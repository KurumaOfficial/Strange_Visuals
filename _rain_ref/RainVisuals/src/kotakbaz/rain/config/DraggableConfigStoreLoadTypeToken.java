package kotakbaz.rain.config;

import com.google.gson.reflect.TypeToken;

import kotakbaz.rain.ui.hud.DraggableElement;

import java.util.Map;

public final class DraggableConfigStoreLoadTypeToken
        extends TypeToken<Map<String, ? extends DraggableElement>> {
    public DraggableConfigStoreLoadTypeToken() {
        super();
    }
}
