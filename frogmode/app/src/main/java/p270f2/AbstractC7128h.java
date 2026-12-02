package p270f2;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import p003A2.C0047P;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;

/* renamed from: f2.h */
/* loaded from: classes3.dex */
public abstract class AbstractC7128h {

    /* renamed from: a */
    public static final LinkedHashMap f28685a;

    static {
        C0047P c0047p = new C0047P(4, 11);
        c0047p.mo96C("TransformerInternal", AbstractC8318Q.m13924t("Start"));
        c0047p.mo96C("AssetLoader", AbstractC8318Q.m13925u("InputFormat", "OutputFormat"));
        Object[] objArr = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        AbstractC8367u.m13977e(objArr);
        c0047p.mo96C("AudioDecoder", AbstractC8318Q.m13920n(6, objArr));
        c0047p.mo96C("AudioGraph", AbstractC8318Q.m13925u("RegisterNewInputStream", "OutputEnded"));
        Object[] objArr2 = {"RegisterNewInputStream", "OutputFormat", "ProducedOutput"};
        AbstractC8367u.m13977e(objArr2);
        c0047p.mo96C("AudioMixer", AbstractC8318Q.m13920n(3, objArr2));
        Object[] objArr3 = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        AbstractC8367u.m13977e(objArr3);
        c0047p.mo96C("AudioEncoder", AbstractC8318Q.m13920n(6, objArr3));
        Object[] objArr4 = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        AbstractC8367u.m13977e(objArr4);
        c0047p.mo96C("VideoDecoder", AbstractC8318Q.m13920n(6, objArr4));
        Object[] objArr5 = {"RegisterNewInputStream", "SurfaceTextureInput", "QueueFrame", "QueueBitmap", "QueueTexture", "RenderedToOutputSurface", "OutputTextureRendered", "ReceiveEndOfAllInput", "SignalEnded"};
        AbstractC8367u.m13977e(objArr5);
        c0047p.mo96C("VideoFrameProcessor", AbstractC8318Q.m13920n(9, objArr5));
        c0047p.mo96C("ExternalTextureManager", AbstractC8318Q.m13925u("SignalEOS", "SurfaceTextureTransformFix"));
        c0047p.mo96C("BitmapTextureManager", AbstractC8318Q.m13924t("SignalEOS"));
        c0047p.mo96C("TexIdTextureManager", AbstractC8318Q.m13924t("SignalEOS"));
        c0047p.mo96C("Compositor", AbstractC8318Q.m13924t("OutputTextureRendered"));
        Object[] objArr6 = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        AbstractC8367u.m13977e(objArr6);
        c0047p.mo96C("VideoEncoder", AbstractC8318Q.m13920n(6, objArr6));
        c0047p.mo96C("Muxer", AbstractC8318Q.m13926v("InputFormat", "CanWriteSample", "AcceptedInput", "InputEnded", "OutputEnded"));
        c0047p.mo106c();
        f28685a = new LinkedHashMap();
        SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    public static synchronized void m12461a(boolean z8, boolean z9) {
        synchronized (AbstractC7128h.class) {
            m12462b();
        }
    }

    /* renamed from: b */
    public static synchronized void m12462b() {
        synchronized (AbstractC7128h.class) {
        }
    }

    /* renamed from: c */
    public static synchronized void m12463c() {
        synchronized (AbstractC7128h.class) {
            m12462b();
        }
    }
}
