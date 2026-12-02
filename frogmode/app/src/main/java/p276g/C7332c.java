package p276g;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import java.util.LinkedHashMap;
import p003A2.C0061c;
import p071I1.C1670H;
import p195W6.AbstractC5444k;
import p251d.C6801k;
import p329l5.C9603B5;
import p329l5.C9811Y7;
import p333m0.AbstractC10108l;

/* renamed from: g.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7332c implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ int f30104m;

    /* renamed from: n */
    public final /* synthetic */ Object f30105n;

    /* renamed from: o */
    public final /* synthetic */ Object f30106o;

    /* renamed from: p */
    public final /* synthetic */ Object f30107p;

    /* renamed from: q */
    public final /* synthetic */ Object f30108q;

    public /* synthetic */ C7332c(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f30104m = i8;
        this.f30105n = obj;
        this.f30106o = obj2;
        this.f30107p = obj3;
        this.f30108q = obj4;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        switch (this.f30104m) {
            case 0:
                C6801k c6801k = (C6801k) this.f30105n;
                AbstractC5444k.m9028h(c6801k, "this$0");
                String str = (String) this.f30106o;
                C0061c c0061c = (C0061c) this.f30107p;
                C1670H c1670h = (C1670H) this.f30108q;
                EnumC6222o enumC6222o2 = EnumC6222o.ON_START;
                LinkedHashMap linkedHashMap = c6801k.f27257e;
                if (enumC6222o2 != enumC6222o) {
                    if (EnumC6222o.ON_STOP != enumC6222o) {
                        if (EnumC6222o.ON_DESTROY == enumC6222o) {
                            c6801k.m12128e(str);
                            break;
                        }
                    } else {
                        linkedHashMap.remove(str);
                        break;
                    }
                } else {
                    linkedHashMap.put(str, new C7333d(c0061c, c1670h));
                    LinkedHashMap linkedHashMap2 = c6801k.f27258f;
                    if (linkedHashMap2.containsKey(str)) {
                        Object obj = linkedHashMap2.get(str);
                        linkedHashMap2.remove(str);
                        c0061c.mo186f(obj);
                    }
                    Bundle bundle = c6801k.f27259g;
                    C7330a c7330a = (C7330a) AbstractC10108l.m16127f0(str, bundle);
                    if (c7330a != null) {
                        bundle.remove(str);
                        c0061c.mo186f(new C7330a(c7330a.f30103n, c7330a.f30102m));
                        break;
                    }
                }
                break;
            default:
                EnumC6222o enumC6222o3 = EnumC6222o.ON_RESUME;
                SensorManager sensorManager = (SensorManager) this.f30106o;
                C9603B5 c9603b5 = (C9603B5) this.f30107p;
                if (enumC6222o == enumC6222o3) {
                    C9811Y7 c9811y7 = (C9811Y7) this.f30105n;
                    c9811y7.f41655e = false;
                    c9811y7.f41651a.m8387g(0.0f);
                    c9811y7.f41652b.m8387g(0.0f);
                    sensorManager.registerListener(c9603b5, (Sensor) this.f30108q, 1);
                }
                if (enumC6222o == EnumC6222o.ON_PAUSE) {
                    sensorManager.unregisterListener(c9603b5);
                    break;
                }
                break;
        }
    }
}
