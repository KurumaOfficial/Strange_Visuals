package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.shader.ShaderException;

public class RenderErrorPrinter {
    private static final String separateLine = "-----------------------------------";

    public static void printAndExit(ShaderException var0) {
        StringBuilder var1 = new StringBuilder();
        var1.append("\n");
        var1.append("-----------------------------------".concat("\n"));
        var1.append("Renderer error occurred!\n");
        var1.append("-----------------------------------".concat("\n"));
        var1.append("Whats wrong?\n\n");
        var1.append(var0.getDescription().concat("\n"));
        var1.append("-----------------------------------".concat("\n"));
        var1.append("Details:\n\n");
        var1.append(var0.getDetails().concat("\n"));
        var1.append("-----------------------------------".concat("\n"));
        var1.append("Possible reasons:\n\n");

        for (int var2 = 0; var2 < var0.getReasons().length; var2++) {
            var1.append(var2 + 1).append(".").append(var0.getReasons()[var2]).append("\n");
        }

        var1.append("-----------------------------------".concat("\n"));
        var1.append("Possible solutions:\n\n");

        for (int var3 = 0; var3 < var0.getSolutions().length; var3++) {
            var1.append(var3 + 1).append(".").append(var0.getSolutions()[var3]).append("\n");
        }

        var1.append("-----------------------------------");
        ChromaRenderer.getLogger().error(var1.toString());
        var0.printStackTrace();
        System.exit(-1);
    }
}
