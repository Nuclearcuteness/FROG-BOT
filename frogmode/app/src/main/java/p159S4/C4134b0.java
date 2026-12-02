package p159S4;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.WindowManager;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.data.model.Media;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p069I.C1522f;
import p070I0.C1660z;
import p109M4.C3057n0;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3216d;
import p121O0.C3223k;
import p121O0.C3235w;
import p141Q4.C3679c;
import p150R4.C3954t1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.C5354h1;
import p195W6.AbstractC5444k;
import p249c7.InterfaceC6566e;
import p257d5.AbstractC6858D;
import p261e0.C6928a;
import p273f5.C7295r1;
import p276g.C7332c;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8197p6;
import p300i5.C7933O;
import p300i5.C8086e5;
import p302i7.C8382d;
import p304j$.time.LocalDate;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9181U7;
import p320k5.C9357n0;
import p329l5.C9603B5;
import p329l5.C9612C5;
import p329l5.C9733Q0;
import p329l5.C9741R0;
import p329l5.C9811Y7;
import p329l5.C9906j;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p433y0.C12056c;
import p433y0.InterfaceC12055b;

/* renamed from: S4.b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4134b0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15295m;

    /* renamed from: n */
    public final /* synthetic */ boolean f15296n;

    /* renamed from: o */
    public final /* synthetic */ Object f15297o;

    /* renamed from: p */
    public final /* synthetic */ Object f15298p;

    /* renamed from: q */
    public final /* synthetic */ Object f15299q;

    public /* synthetic */ C4134b0(Activity activity, C3679c c3679c, boolean z8, InterfaceC5122Z interfaceC5122Z) {
        this.f15295m = 4;
        this.f15298p = activity;
        this.f15297o = c3679c;
        this.f15296n = z8;
        this.f15299q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Sensor sensor;
        Sensor defaultSensor;
        C9811Y7 c9811y7;
        Object obj2 = null;
        C0900B c0900b = C0900B.f3255a;
        char c6 = 1;
        int i8 = 0;
        Object obj3 = this.f15299q;
        Object obj4 = this.f15298p;
        boolean z8 = this.f15296n;
        Object obj5 = this.f15297o;
        switch (this.f15295m) {
            case 0:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                if (((C3679c) obj5).m6847i()) {
                    C1522f c1522f = AbstractC4167m0.f15566a;
                    if (!((Boolean) ((InterfaceC5122Z) obj3).getValue()).booleanValue()) {
                        interfaceC10251j.mo3055d(false);
                    }
                }
                if (z8) {
                    interfaceC10251j.mo3056e((C10257p) obj4);
                }
                return c0900b;
            case 1:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                Media media = (Media) obj5;
                AbstractC3234v.m5635f(c3223k, media.getTitle().getPreferred());
                List m2345h0 = AbstractC1148q.m2345h0(new C3216d(z8 ? "Read" : "Watch", new C4161k0((InterfaceC5042c) obj4, media, 6)), new C3216d("Skip", new C3954t1(5, (InterfaceC5040a) obj3)));
                C3235w c3235w = AbstractC3222j.f11617v;
                InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[25];
                c3235w.m5642a(c3223k, m2345h0);
                return c0900b;
            case 2:
                LocalDate localDate = (LocalDate) obj;
                AbstractC5444k.m9028h(localDate, "date");
                if (z8 && ((C5130d0) ((C0396I) obj5).f1344d.f1003b).m8389f() > 0) {
                    DateTimeFormatter dateTimeFormatter = AbstractC6858D.f27440a;
                    ((InterfaceC5122Z) obj3).setValue(Boolean.TRUE);
                }
                ((InterfaceC5042c) obj4).mo350c(localDate);
                return c0900b;
            case 3:
                Set set = AbstractC7979T1.f33363a;
                AbstractC5147m.m8423B((C5130d0) obj4, 1);
                C5136g0 c5136g0 = (C5136g0) obj3;
                if (((Boolean) c5136g0.getValue()).booleanValue()) {
                    C3057n0.f11008a.m5415e("EmbedWebView TV controls closed pointer");
                    c5136g0.setValue(Boolean.FALSE);
                } else {
                    float f8 = AbstractC8197p6.f35031a;
                    if (!z8) {
                        C1660z c1660z = ((C12056c) ((InterfaceC12055b) obj5)).f50849a.f5684o;
                        obj2 = Boolean.valueOf(c1660z.isInTouchMode() ? c1660z.requestFocusFromTouch() : true);
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    if (obj2 == null) {
                        obj2 = "screen-reader";
                    }
                    c3057n0.m5415e("EmbedWebView TV controls opened pointer keyboardMode=" + obj2);
                    c5136g0.setValue(Boolean.TRUE);
                }
                return c0900b;
            case 4:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C3679c c3679c = (C3679c) obj5;
                Activity activity = (Activity) obj4;
                if (activity != null && !c3679c.m6847i() && !z8) {
                    activity.setRequestedOrientation(((Boolean) ((InterfaceC5122Z) obj3).getValue()).booleanValue() ? 6 : -1);
                }
                return new C7933O(activity, c3679c, z8, 1);
            case 5:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C9181U7 c9181u7 = (C9181U7) obj3;
                String str = (String) obj4;
                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9733Q0(i8, str, c9181u7), true, 1492652563), 3);
                List list = (List) obj5;
                interfaceC0425y.mo988c(list.size(), new C8382d(new C9906j(15), 4, list), new C7295r1(11, list, false), new C6928a(new C9741R0(list, str, c9181u7, 0), true, -632812321));
                if (z8) {
                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9733Q0(c6 == true ? 1 : 0, str, c9181u7), true, -644239336), 3);
                }
                return c0900b;
            case 6:
                C5354h1.m8840g((InterfaceC5122Z) obj3, (C9357n0) obj5, (C9181U7) obj4, z8, ((Boolean) obj).booleanValue());
                return c0900b;
            default:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                Context context = (Context) obj5;
                Object systemService = context.getSystemService("sensor");
                SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
                if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(9)) == null) {
                    if (sensorManager == null) {
                        sensor = null;
                        c9811y7 = (C9811Y7) obj4;
                        if (z8 || sensorManager == null || sensor == null) {
                            c9811y7.f41655e = false;
                            c9811y7.f41651a.m8387g(0.0f);
                            c9811y7.f41652b.m8387g(0.0f);
                            return new C9612C5(0);
                        }
                        Object systemService2 = context.getSystemService("window");
                        WindowManager windowManager = systemService2 instanceof WindowManager ? (WindowManager) systemService2 : null;
                        SensorManager sensorManager2 = sensorManager;
                        C9603B5 c9603b5 = new C9603B5(c9811y7, windowManager != null ? windowManager.getDefaultDisplay() : null);
                        int i9 = 1;
                        C7332c c7332c = new C7332c(c9811y7, sensorManager2, c9603b5, sensor, i9);
                        InterfaceC6230w interfaceC6230w = (InterfaceC6230w) obj3;
                        interfaceC6230w.mo3697h().mo5282a(c7332c);
                        return new C8086e5(interfaceC6230w, c7332c, sensorManager2, c9603b5, i9);
                    }
                    defaultSensor = sensorManager.getDefaultSensor(1);
                }
                sensor = defaultSensor;
                c9811y7 = (C9811Y7) obj4;
                if (z8) {
                }
                c9811y7.f41655e = false;
                c9811y7.f41651a.m8387g(0.0f);
                c9811y7.f41652b.m8387g(0.0f);
                return new C9612C5(0);
        }
    }

    public /* synthetic */ C4134b0(Object obj, Object obj2, Object obj3, boolean z8, int i8) {
        this.f15295m = i8;
        this.f15297o = obj;
        this.f15296n = z8;
        this.f15298p = obj2;
        this.f15299q = obj3;
    }

    public /* synthetic */ C4134b0(boolean z8, Object obj, Object obj2, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f15295m = i8;
        this.f15296n = z8;
        this.f15297o = obj;
        this.f15298p = obj2;
        this.f15299q = interfaceC5122Z;
    }
}
