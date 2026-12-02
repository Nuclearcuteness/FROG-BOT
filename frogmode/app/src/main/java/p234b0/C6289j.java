package p234b0;

import java.util.Iterator;
import java.util.Map;
import p050F6.AbstractC1142k;
import p159S4.AbstractC4069E1;
import p214Z.InterfaceC5781b;

/* renamed from: b0.j */
/* loaded from: classes.dex */
public final class C6289j extends AbstractC1142k implements InterfaceC5781b {

    /* renamed from: m */
    public final C6282c f25461m;

    public C6289j(C6282c c6282c) {
        this.f25461m = c6282c;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        C6282c c6282c = this.f25461m;
        c6282c.getClass();
        return c6282c.f25444n;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!AbstractC4069E1.m7240z(entry)) {
            return false;
        }
        Object key = entry.getKey();
        C6282c c6282c = this.f25461m;
        Object obj2 = c6282c.get(key);
        return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c6282c.containsKey(entry.getKey());
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C6282c c6282c = this.f25461m;
        AbstractC6295p[] abstractC6295pArr = new AbstractC6295p[8];
        for (int i8 = 0; i8 < 8; i8++) {
            abstractC6295pArr[i8] = new C6296q();
        }
        return new C6290k(c6282c.f25443m, abstractC6295pArr);
    }
}
