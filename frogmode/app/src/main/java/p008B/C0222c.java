package p008B;

import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import p004A3.C0113E;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.c */
/* loaded from: classes.dex */
public final class C0222c implements InterfaceC0232h, InterfaceC0226e {

    /* renamed from: a */
    public final /* synthetic */ int f775a;

    public /* synthetic */ C0222c(int i8) {
        this.f775a = i8;
    }

    /* renamed from: d */
    public static final C0218a m555d(int i8, String str) {
        WeakHashMap weakHashMap = C0194G0.f664w;
        return new C0218a(i8, str);
    }

    /* renamed from: e */
    public static final C0188D0 m556e(int i8, String str) {
        WeakHashMap weakHashMap = C0194G0.f664w;
        return new C0188D0(new C0229f0(0, 0, 0, 0), str);
    }

    /* renamed from: f */
    public static C0194G0 m557f(C5155q c5155q) {
        C0194G0 c0194g0;
        View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
        WeakHashMap weakHashMap = C0194G0.f664w;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new C0194G0(view);
                    weakHashMap.put(view, obj);
                }
                c0194g0 = (C0194G0) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean m8524i = c5155q.m8524i(c0194g0) | c5155q.m8524i(view);
        Object m8497O = c5155q.m8497O();
        if (m8524i || m8497O == C5145l.f20694a) {
            m8497O = new C0113E(c0194g0, 2, view);
            c5155q.m8525i0(m8497O);
        }
        AbstractC5157r.m8576c(c0194g0, (InterfaceC5042c) m8497O, c5155q);
        return c0194g0;
    }

    @Override // p008B.InterfaceC0232h, p008B.InterfaceC0226e
    /* renamed from: a */
    public float mo534a() {
        switch (this.f775a) {
        }
        return 0;
    }

    @Override // p008B.InterfaceC0226e
    /* renamed from: b */
    public void mo535b(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, EnumC6458m enumC6458m, int[] iArr2) {
        switch (this.f775a) {
            case 1:
                if (enumC6458m != EnumC6458m.f25999m) {
                    AbstractC0240l.m572c(iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0240l.m573d(i8, iArr, iArr2, false);
                    break;
                }
            default:
                if (enumC6458m != EnumC6458m.f25999m) {
                    AbstractC0240l.m573d(i8, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0240l.m572c(iArr, iArr2, false);
                    break;
                }
        }
    }

    @Override // p008B.InterfaceC0232h
    /* renamed from: c */
    public void mo558c(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, int[] iArr2) {
        switch (this.f775a) {
            case 0:
                AbstractC0240l.m573d(i8, iArr, iArr2, false);
                break;
            default:
                AbstractC0240l.m572c(iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f775a) {
            case 0:
                return "Arrangement#Bottom";
            case 1:
                return "Arrangement#End";
            case 2:
                return "Arrangement#Start";
            case 3:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }
}
