package p329l5;

import com.anilili.MainActivity;
import java.util.Iterator;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p248c5.C6532O;
import p248c5.C6536a;
import p248c5.C6542g;
import p320k5.C9402s0;
import p322k7.C9528m0;
import p420w4.AbstractC11802e0;
import p437y4.C12263z1;
import p445z3.C12363D;

/* renamed from: l5.R2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9743R2 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f41192u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9743R2(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f41192u = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C6536a c6536a;
        Object value;
        switch (this.f41192u) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                C9402s0 c9402s0 = (C9402s0) this.f22094n;
                c9402s0.f39697p.setValue(bool);
                c9402s0.f39682a.edit().putBoolean("tilt", booleanValue).apply();
                return C0900B.f3255a;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                C9402s0 c9402s02 = (C9402s0) this.f22094n;
                c9402s02.getClass();
                if (Math.abs(floatValue) <= Float.MAX_VALUE) {
                    float m6300D = AbstractC3487a.m6300D(floatValue, 0.0f, 1.0f);
                    C5128c0 c5128c0 = c9402s02.f39696o;
                    c5128c0.m8387g(m6300D);
                    c9402s02.f39682a.edit().putFloat("tiltIntensity", c5128c0.m8386f()).apply();
                }
                return C0900B.f3255a;
            case 2:
                ((C9402s0) this.f22094n).m15646p(((Boolean) obj).booleanValue());
                return C0900B.f3255a;
            case 3:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                MainActivity mainActivity = (MainActivity) this.f22094n;
                if (mainActivity.f26537P != booleanValue2) {
                    mainActivity.f26537P = booleanValue2;
                    mainActivity.m11527l();
                }
                return C0900B.f3255a;
            case 4:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "p0");
                AbstractC11802e0.m19023h((C12363D) this.f22094n, str);
                return C0900B.f3255a;
            case 5:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "p0");
                AbstractC11802e0.m19023h((C12363D) this.f22094n, str2);
                return C0900B.f3255a;
            case 6:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "p0");
                C6532O c6532o = (C6532O) this.f22094n;
                c6532o.getClass();
                C9528m0 c9528m0 = c6532o.f26384h;
                Iterator it = ((C6542g) c9528m0.getValue()).f26436e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        c6536a = it.next();
                        if (AbstractC5444k.m9023c(((C6536a) c6536a).f26402a, str3)) {
                        }
                    } else {
                        c6536a = 0;
                    }
                }
                C6536a c6536a2 = c6536a;
                if (c6536a2 != null && (!c6536a2.equals(c6532o.f26382f) || ((C6542g) c9528m0.getValue()).f26432a == null)) {
                    String str4 = c6536a2.f26402a;
                    c6532o.f26381e = str4;
                    c6532o.f26380d.edit().putString("source", str4).apply();
                    do {
                        value = c9528m0.getValue();
                    } while (!c9528m0.m15771h(value, C6542g.m11525a((C6542g) value, null, null, false, null, null, c6536a2, 31)));
                    c6532o.m11476k(c6536a2);
                    c6532o.m11474i(true);
                }
                return C0900B.f3255a;
            default:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "p0");
                ((C12263z1) this.f22094n).getClass();
                return C12263z1.m19473a(str5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9743R2() {
        super(1, 0, C12263z1.class, C12263z1.f51811a, "declaredLanguage", "declaredLanguage(Ljava/lang/String;)Ljava/lang/String;");
        this.f41192u = 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9743R2(int i8, Object obj) {
        super(1, 1, AbstractC11802e0.class, obj, "navigateTab", "navigateTab(Landroidx/navigation/NavController;Ljava/lang/String;)V");
        this.f41192u = i8;
        switch (i8) {
            case 5:
                super(1, 1, AbstractC11802e0.class, obj, "navigateTab", "navigateTab(Landroidx/navigation/NavController;Ljava/lang/String;)V");
                break;
            case 6:
                super(1, 0, C6532O.class, obj, "selectSource", "selectSource(Ljava/lang/String;)V");
                break;
            default:
                break;
        }
    }
}
