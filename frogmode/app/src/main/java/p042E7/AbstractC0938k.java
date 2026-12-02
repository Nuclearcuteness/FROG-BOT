package p042E7;

import java.net.Proxy;

/* renamed from: E7.k */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0938k {

    /* renamed from: a */
    public static final /* synthetic */ int[] f3348a;

    static {
        int[] iArr = new int[Proxy.Type.values().length];
        try {
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f3348a = iArr;
    }
}
