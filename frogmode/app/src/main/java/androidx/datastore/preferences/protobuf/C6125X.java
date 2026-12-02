package androidx.datastore.preferences.protobuf;

import p304j$.util.concurrent.ConcurrentHashMap;
import p407v.AbstractC11375i;

/* renamed from: androidx.datastore.preferences.protobuf.X */
/* loaded from: classes.dex */
public final class C6125X {

    /* renamed from: c */
    public static final C6125X f24658c = new C6125X();

    /* renamed from: b */
    public final ConcurrentHashMap f24660b = new ConcurrentHashMap();

    /* renamed from: a */
    public final C6112J f24659a = new C6112J();

    /* renamed from: a */
    public final InterfaceC6129a0 m10372a(Class cls) {
        InterfaceC6129a0 m10335x;
        Class cls2;
        AbstractC6103A.m10311a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f24660b;
        InterfaceC6129a0 interfaceC6129a0 = (InterfaceC6129a0) concurrentHashMap.get(cls);
        if (interfaceC6129a0 != null) {
            return interfaceC6129a0;
        }
        C6112J c6112j = this.f24659a;
        c6112j.getClass();
        Class cls3 = AbstractC6131b0.f24669a;
        if (!AbstractC6174x.class.isAssignableFrom(cls) && (cls2 = AbstractC6131b0.f24669a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C6127Z mo10321a = ((C6111I) c6112j.f24631a).mo10321a(cls);
        if ((mo10321a.f24667d & 2) == 2) {
            boolean isAssignableFrom = AbstractC6174x.class.isAssignableFrom(cls);
            AbstractC6174x abstractC6174x = mo10321a.f24664a;
            if (isAssignableFrom) {
                m10335x = C6120S.m10371j(AbstractC6131b0.f24671c, AbstractC6160q.f24737a, abstractC6174x);
            } else {
                C6145i0 c6145i0 = AbstractC6131b0.f24670b;
                C6158p c6158p = AbstractC6160q.f24738b;
                if (c6158p == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                m10335x = C6120S.m10371j(c6145i0, c6158p, abstractC6174x);
            }
        } else if (AbstractC6174x.class.isAssignableFrom(cls)) {
            C6158p c6158p2 = null;
            C6121T c6121t = AbstractC6122U.f24657b;
            C6108F c6108f = AbstractC6109G.f24628b;
            C6145i0 c6145i02 = AbstractC6131b0.f24671c;
            if (AbstractC11375i.m18602c(mo10321a.m10376a()) != 1) {
                c6158p2 = AbstractC6160q.f24737a;
            }
            C6158p c6158p3 = c6158p2;
            C6115M c6115m = AbstractC6116N.f24636b;
            int[] iArr = C6119Q.f24638n;
            if (!(mo10321a instanceof C6127Z)) {
                mo10321a.getClass();
                throw new ClassCastException();
            }
            m10335x = C6119Q.m10335x(mo10321a, c6121t, c6108f, c6145i02, c6158p3, c6115m);
        } else {
            C6158p c6158p4 = null;
            C6121T c6121t2 = AbstractC6122U.f24656a;
            C6108F c6108f2 = AbstractC6109G.f24627a;
            C6145i0 c6145i03 = AbstractC6131b0.f24670b;
            if (AbstractC11375i.m18602c(mo10321a.m10376a()) != 1 && (c6158p4 = AbstractC6160q.f24738b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C6158p c6158p5 = c6158p4;
            C6115M c6115m2 = AbstractC6116N.f24635a;
            int[] iArr2 = C6119Q.f24638n;
            if (!(mo10321a instanceof C6127Z)) {
                mo10321a.getClass();
                throw new ClassCastException();
            }
            m10335x = C6119Q.m10335x(mo10321a, c6121t2, c6108f2, c6145i03, c6158p5, c6115m2);
        }
        InterfaceC6129a0 interfaceC6129a02 = (InterfaceC6129a0) concurrentHashMap.putIfAbsent(cls, m10335x);
        return interfaceC6129a02 != null ? interfaceC6129a02 : m10335x;
    }
}
