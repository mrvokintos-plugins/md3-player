package md3player.compat;

import okhttp3.OkHttpClient;

public final class LyricsHttp {
    private LyricsHttp() {}

    public static OkHttpClient.Builder newBuilder() {
        return new OkHttpClient.Builder();
    }
}
