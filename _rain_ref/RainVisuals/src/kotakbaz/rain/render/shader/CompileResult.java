package kotakbaz.rain.render.shader;

public record CompileResult(CompileStatus status, String message) {
    public boolean isFailure() {
        return this.status.equals(CompileStatus.FAILURE);
    }
}
