package p394t1;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import p041E6.C0919r;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p204X6.InterfaceC5668a;

/* renamed from: t1.s */
/* loaded from: classes3.dex */
public final class C10966s implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final ArrayList f46600m = new ArrayList();

    /* renamed from: n */
    public Iterator f46601n;

    public C10966s(C0919r c0919r) {
        this.f46601n = c0919r;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46601n.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f46601n.next();
        View view = (View) next;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        C0919r c0919r = viewGroup != null ? new C0919r(4, viewGroup) : null;
        ArrayList arrayList = this.f46600m;
        if (c0919r != null && c0919r.hasNext()) {
            arrayList.add(this.f46601n);
            this.f46601n = c0919r;
            return next;
        }
        while (!this.f46601n.hasNext() && !arrayList.isEmpty()) {
            this.f46601n = (Iterator) AbstractC1147p.m2307S0(arrayList);
            AbstractC1154w.m2359B0(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
