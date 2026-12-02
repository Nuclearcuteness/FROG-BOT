package p411v3;

import android.os.SystemClock;
import p181V1.C4884g;
import p188W.AbstractC5147m;
import p300i5.C8213r2;
import p301i6.C8310I;
import p301i6.C8352m0;

/* renamed from: v3.N */
/* loaded from: classes3.dex */
public final class C11478N extends Exception {

    /* renamed from: n */
    public static final C8352m0 f48752n;

    /* renamed from: m */
    public final int f48753m;

    static {
        C8310I c8310i = new C8310I(4, 11);
        c8310i.m13900L("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        c8310i.m13900L("ERROR_CODE_IO_UNSPECIFIED", 2000);
        c8310i.m13900L("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        c8310i.m13900L("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        c8310i.m13900L("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        c8310i.m13900L("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        c8310i.m13900L("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        c8310i.m13900L("ERROR_CODE_IO_NO_PERMISSION", 2006);
        c8310i.m13900L("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        c8310i.m13900L("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        c8310i.m13900L("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        c8310i.m13900L("ERROR_CODE_DECODING_FAILED", 3002);
        c8310i.m13900L("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        c8310i.m13900L("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        c8310i.m13900L("ERROR_CODE_ENCODING_FAILED", 4002);
        c8310i.m13900L("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        c8310i.m13900L("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        c8310i.m13900L("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        c8310i.m13900L("ERROR_CODE_MUXING_FAILED", 7001);
        c8310i.m13900L("ERROR_CODE_MUXING_TIMEOUT", 7002);
        c8310i.m13900L("ERROR_CODE_MUXING_APPEND", 7003);
        f48752n = c8310i.mo106c();
    }

    public C11478N(int i8, String str, Throwable th) {
        super(str, th);
        this.f48753m = i8;
        SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    public static C11478N m18732a(int i8, Throwable th) {
        return new C11478N(i8, "Asset loader error", th);
    }

    /* renamed from: b */
    public static C11478N m18733b(C4884g c4884g, String str) {
        StringBuilder m8452w = AbstractC5147m.m8452w("Audio error: ", str, ", audioFormat=");
        m8452w.append(c4884g.f19515m);
        return new C11478N(6001, m8452w.toString(), c4884g);
    }

    /* renamed from: c */
    public static C11478N m18734c(Exception exc, int i8, C8213r2 c8213r2) {
        return new C11478N(i8, "Codec exception: " + c8213r2, exc);
    }

    /* renamed from: d */
    public static C11478N m18735d(RuntimeException runtimeException) {
        return new C11478N(1001, "Unexpected runtime error", runtimeException);
    }
}
