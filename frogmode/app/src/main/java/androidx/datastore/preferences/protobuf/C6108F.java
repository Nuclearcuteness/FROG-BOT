package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.F */
/* loaded from: classes.dex */
public final class C6108F {
    /* renamed from: a */
    public static AbstractC6130b m10320a(long j8, Object obj) {
        AbstractC6130b abstractC6130b = (AbstractC6130b) ((InterfaceC6177z) AbstractC6157o0.f24731c.m10521h(j8, obj));
        if (abstractC6130b.m10380b()) {
            return abstractC6130b;
        }
        C6126Y c6126y = (C6126Y) abstractC6130b;
        int size = c6126y.size();
        C6126Y m10375l = c6126y.m10375l(size == 0 ? 10 : size * 2);
        AbstractC6157o0.m10541o(j8, obj, m10375l);
        return m10375l;
    }
}
