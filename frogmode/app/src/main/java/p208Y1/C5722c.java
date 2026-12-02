package p208Y1;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: Y1.c */
/* loaded from: classes3.dex */
public final class C5722c extends AbstractC5724e {

    /* renamed from: o */
    public final long f22677o;

    /* renamed from: p */
    public final ArrayList f22678p;

    /* renamed from: q */
    public final ArrayList f22679q;

    public C5722c(int i8, long j8) {
        super(i8);
        this.f22677o = j8;
        this.f22678p = new ArrayList();
        this.f22679q = new ArrayList();
    }

    /* renamed from: f */
    public final C5722c m9528f(int i8) {
        ArrayList arrayList = this.f22679q;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C5722c c5722c = (C5722c) arrayList.get(i9);
            if (c5722c.f22682n == i8) {
                return c5722c;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C5723d m9529g(int i8) {
        ArrayList arrayList = this.f22678p;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C5723d c5723d = (C5723d) arrayList.get(i9);
            if (c5723d.f22682n == i8) {
                return c5723d;
            }
        }
        return null;
    }

    @Override // p208Y1.AbstractC5724e
    public final String toString() {
        return AbstractC5724e.m9530c(this.f22682n) + " leaves: " + Arrays.toString(this.f22678p.toArray()) + " containers: " + Arrays.toString(this.f22679q.toArray());
    }
}
