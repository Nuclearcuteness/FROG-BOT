package p188W;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import p204X6.InterfaceC5668a;

/* renamed from: W.E0 */
/* loaded from: classes3.dex */
public final class C5082E0 implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final C5080D0 f20551m;

    /* renamed from: n */
    public final int f20552n;

    /* renamed from: o */
    public final int f20553o;

    public C5082E0(C5080D0 c5080d0, int i8, int i9) {
        this.f20551m = c5080d0;
        this.f20552n = i8;
        this.f20553o = i9;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i8;
        ArrayList arrayList;
        int m8577c0;
        C5080D0 c5080d0 = this.f20551m;
        if (c5080d0.f20541s != this.f20553o) {
            throw new ConcurrentModificationException();
        }
        HashMap hashMap = c5080d0.f20543u;
        C5127c c5127c = null;
        int i9 = this.f20552n;
        if (hashMap != null) {
            if (c5080d0.f20540r) {
                AbstractC5157r.m8546A("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i9 >= 0 && i9 < (i8 = c5080d0.f20536n) && (m8577c0 = AbstractC5157r.m8577c0((arrayList = c5080d0.f20542t), i9, i8)) >= 0) {
                c5127c = (C5127c) arrayList.get(m8577c0);
            }
            if (c5127c != null) {
            }
        }
        return new C5095L(c5080d0, i9 + 1, c5080d0.f20535m[(i9 * 5) + 3] + i9);
    }
}
