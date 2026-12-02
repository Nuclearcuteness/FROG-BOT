package p335m2;

import android.os.Build;
import java.util.UUID;
import p262e2.InterfaceC6934a;

/* renamed from: m2.v */
/* loaded from: classes3.dex */
public final class C10141v implements InterfaceC6934a {

    /* renamed from: c */
    public static final boolean f43393c;

    /* renamed from: a */
    public final UUID f43394a;

    /* renamed from: b */
    public final byte[] f43395b;

    static {
        boolean z8;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z8 = true;
                f43393c = z8;
            }
        }
        z8 = false;
        f43393c = z8;
    }

    public C10141v(UUID uuid, byte[] bArr) {
        this.f43394a = uuid;
        this.f43395b = bArr;
    }
}
