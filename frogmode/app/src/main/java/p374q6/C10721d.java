package p374q6;

import java.util.Date;
import java.util.HashMap;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10357f;
import p356o6.InterfaceC10358g;
import p365p6.InterfaceC10646a;

/* renamed from: q6.d */
/* loaded from: classes3.dex */
public final class C10721d implements InterfaceC10646a {

    /* renamed from: f */
    public static final C10719b f45648f;

    /* renamed from: g */
    public static final C10719b f45649g;

    /* renamed from: a */
    public final HashMap f45651a;

    /* renamed from: b */
    public final HashMap f45652b;

    /* renamed from: c */
    public final C10718a f45653c;

    /* renamed from: d */
    public boolean f45654d;

    /* renamed from: e */
    public static final C10718a f45647e = new C10718a(0);

    /* renamed from: h */
    public static final C10720c f45650h = new C10720c();

    /* JADX WARN: Type inference failed for: r0v1, types: [q6.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [q6.b] */
    static {
        final int i8 = 0;
        f45648f = new InterfaceC10357f() { // from class: q6.b
            @Override // p356o6.InterfaceC10352a
            /* renamed from: a */
            public final void mo16580a(Object obj, Object obj2) {
                switch (i8) {
                    case 0:
                        ((InterfaceC10358g) obj2).mo16584b((String) obj);
                        break;
                    default:
                        ((InterfaceC10358g) obj2).mo16585c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i9 = 1;
        f45649g = new InterfaceC10357f() { // from class: q6.b
            @Override // p356o6.InterfaceC10352a
            /* renamed from: a */
            public final void mo16580a(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        ((InterfaceC10358g) obj2).mo16584b((String) obj);
                        break;
                    default:
                        ((InterfaceC10358g) obj2).mo16585c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public C10721d() {
        HashMap hashMap = new HashMap();
        this.f45651a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f45652b = hashMap2;
        this.f45653c = f45647e;
        this.f45654d = false;
        hashMap2.put(String.class, f45648f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, f45649g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, f45650h);
        hashMap.remove(Date.class);
    }

    /* renamed from: a */
    public final InterfaceC10646a m17195a(Class cls, InterfaceC10355d interfaceC10355d) {
        this.f45651a.put(cls, interfaceC10355d);
        this.f45652b.remove(cls);
        return this;
    }
}
