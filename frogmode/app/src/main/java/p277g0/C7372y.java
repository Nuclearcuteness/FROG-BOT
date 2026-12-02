package p277g0;

import java.util.ConcurrentModificationException;
import java.util.Map;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5671d;

/* renamed from: g0.y */
/* loaded from: classes3.dex */
public final class C7372y implements Map.Entry, InterfaceC5671d {

    /* renamed from: m */
    public final Object f30230m;

    /* renamed from: n */
    public Object f30231n;

    /* renamed from: o */
    public final /* synthetic */ C7373z f30232o;

    public C7372y(C7373z c7373z) {
        this.f30232o = c7373z;
        Map.Entry entry = c7373z.f30236p;
        AbstractC5444k.m9025e(entry);
        this.f30230m = entry.getKey();
        Map.Entry entry2 = c7373z.f30236p;
        AbstractC5444k.m9025e(entry2);
        this.f30231n = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f30230m;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f30231n;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C7373z c7373z = this.f30232o;
        if (c7373z.f30233m.m12748c().f30203d != c7373z.f30235o) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.f30231n;
        c7373z.f30233m.put(this.f30230m, obj);
        this.f30231n = obj;
        return obj2;
    }
}
