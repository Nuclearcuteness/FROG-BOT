package p379r2;

import android.os.Build;

/* renamed from: r2.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10757i implements InterfaceC10772x {

    /* renamed from: a */
    public static final C10757i f45751a = new C10757i();

    /* renamed from: b */
    public static final C10757i f45752b = new C10757i();

    @Override // p379r2.InterfaceC10772x
    /* renamed from: a */
    public int mo17253a(Object obj) {
        String str = ((C10762n) obj).f45754a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
