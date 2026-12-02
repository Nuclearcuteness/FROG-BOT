package p364p5;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
import p159S4.AbstractC4069E1;

/* renamed from: p5.m */
/* loaded from: classes3.dex */
public final class C10635m {

    /* renamed from: a */
    public final long f45364a;

    public C10635m(long j8) {
        this.f45364a = j8;
    }

    /* renamed from: a */
    public static C10635m m17136a(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? new C10635m(Long.parseLong(jsonReader.nextString())) : new C10635m(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10635m) {
            if (this.f45364a == ((C10635m) obj).f45364a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f45364a;
        return ((int) (j8 ^ (j8 >>> 32))) ^ 1000003;
    }

    public final String toString() {
        return AbstractC4069E1.m7230p(this.f45364a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
