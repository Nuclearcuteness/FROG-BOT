package p289h3;

import android.text.TextUtils;
import com.google.android.gms.internal.cast.AbstractC6581D;
import p129P.AbstractC3489c;

/* renamed from: h3.b */
/* loaded from: classes3.dex */
public final class C7559b {

    /* renamed from: a */
    public final int f31208a;

    /* renamed from: b */
    public final int f31209b;

    /* renamed from: c */
    public final int f31210c;

    /* renamed from: d */
    public final int f31211d;

    /* renamed from: e */
    public final int f31212e;

    /* renamed from: f */
    public final int f31213f;

    public /* synthetic */ C7559b(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f31208a = i8;
        this.f31209b = i9;
        this.f31210c = i10;
        this.f31211d = i11;
        this.f31212e = i12;
        this.f31213f = i13;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C7559b m13165a(String str) {
        char c6;
        AbstractC3489c.m6489z(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < split.length; i13++) {
            String m11801z = AbstractC6581D.m11801z(split[i13].trim());
            m11801z.getClass();
            switch (m11801z.hashCode()) {
                case 100571:
                    if (m11801z.equals("end")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3556653:
                    if (m11801z.equals("text")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 102749521:
                    if (m11801z.equals("layer")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 109757538:
                    if (m11801z.equals("start")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 109780401:
                    if (m11801z.equals("style")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    i10 = i13;
                    break;
                case 1:
                    i12 = i13;
                    break;
                case 2:
                    i8 = i13;
                    break;
                case 3:
                    i9 = i13;
                    break;
                case 4:
                    i11 = i13;
                    break;
            }
        }
        if (i9 == -1 || i10 == -1 || i12 == -1) {
            return null;
        }
        return new C7559b(i8, i9, i10, i11, i12, split.length);
    }
}
