package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.cast.H2 */
/* loaded from: classes3.dex */
public final class C6600H2 {

    /* renamed from: c */
    public static final C6600H2 f26816c = new C6600H2();

    /* renamed from: b */
    public final ConcurrentHashMap f26818b = new ConcurrentHashMap();

    /* renamed from: a */
    public final C6768x2 f26817a = new C6768x2();

    /* renamed from: a */
    public final InterfaceC6612K2 m11818a(Class cls) {
        InterfaceC6612K2 m11751k;
        Class cls2;
        Charset charset = AbstractC6732o2.f27140a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f26818b;
        InterfaceC6612K2 interfaceC6612K2 = (InterfaceC6612K2) concurrentHashMap.get(cls);
        if (interfaceC6612K2 != null) {
            return interfaceC6612K2;
        }
        C6768x2 c6768x2 = this.f26817a;
        c6768x2.getClass();
        Class cls3 = AbstractC6616L2.f26852a;
        if (!AbstractC6708i2.class.isAssignableFrom(cls) && (cls2 = AbstractC6616L2.f26852a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C6608J2 mo11683a = ((C6764w2) c6768x2.f27196m).mo11683a(cls);
        if ((mo11683a.f26840d & 2) == 2) {
            boolean isAssignableFrom = AbstractC6708i2.class.isAssignableFrom(cls);
            AbstractC6662X1 abstractC6662X1 = mo11683a.f26837a;
            if (isAssignableFrom) {
                m11751k = new C6584D2(AbstractC6616L2.f26854c, AbstractC6692e2.f27009a, abstractC6662X1);
            } else {
                C6628O2 c6628o2 = AbstractC6616L2.f26853b;
                C6688d2 c6688d2 = AbstractC6692e2.f27010b;
                if (c6688d2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                m11751k = new C6584D2(c6628o2, c6688d2, abstractC6662X1);
            }
        } else if (AbstractC6708i2.class.isAssignableFrom(cls)) {
            if (mo11683a.m11823a() - 1 != 1) {
                int i8 = AbstractC6592F2.f26801a;
                C6752t2 c6752t2 = AbstractC6756u2.f27178b;
                C6628O2 c6628o22 = AbstractC6616L2.f26854c;
                C6688d2 c6688d22 = AbstractC6692e2.f27009a;
                int i9 = AbstractC6776z2.f27199a;
                m11751k = C6580C2.m11751k(mo11683a, c6752t2, c6628o22, c6688d22);
            } else {
                int i10 = AbstractC6592F2.f26801a;
                C6752t2 c6752t22 = AbstractC6756u2.f27178b;
                C6628O2 c6628o23 = AbstractC6616L2.f26854c;
                int i11 = AbstractC6776z2.f27199a;
                m11751k = C6580C2.m11751k(mo11683a, c6752t22, c6628o23, null);
            }
        } else if (mo11683a.m11823a() - 1 != 1) {
            int i12 = AbstractC6592F2.f26801a;
            C6748s2 c6748s2 = AbstractC6756u2.f27177a;
            C6628O2 c6628o24 = AbstractC6616L2.f26853b;
            C6688d2 c6688d23 = AbstractC6692e2.f27010b;
            if (c6688d23 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            int i13 = AbstractC6776z2.f27199a;
            m11751k = C6580C2.m11751k(mo11683a, c6748s2, c6628o24, c6688d23);
        } else {
            int i14 = AbstractC6592F2.f26801a;
            C6748s2 c6748s22 = AbstractC6756u2.f27177a;
            C6628O2 c6628o25 = AbstractC6616L2.f26853b;
            int i15 = AbstractC6776z2.f27199a;
            m11751k = C6580C2.m11751k(mo11683a, c6748s22, c6628o25, null);
        }
        InterfaceC6612K2 interfaceC6612K22 = (InterfaceC6612K2) concurrentHashMap.putIfAbsent(cls, m11751k);
        return interfaceC6612K22 == null ? m11751k : interfaceC6612K22;
    }
}
