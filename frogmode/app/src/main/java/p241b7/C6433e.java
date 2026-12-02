package p241b7;

import java.util.NoSuchElementException;
import p050F6.AbstractC1124F;

/* renamed from: b7.e */
/* loaded from: classes.dex */
public final class C6433e extends AbstractC1124F {

    /* renamed from: m */
    public final int f25938m;

    /* renamed from: n */
    public final int f25939n;

    /* renamed from: o */
    public boolean f25940o;

    /* renamed from: p */
    public int f25941p;

    public C6433e(int i8, int i9, int i10) {
        this.f25938m = i10;
        this.f25939n = i9;
        boolean z8 = false;
        if (i10 <= 0 ? i8 >= i9 : i8 <= i9) {
            z8 = true;
        }
        this.f25940o = z8;
        this.f25941p = z8 ? i8 : i9;
    }

    @Override // p050F6.AbstractC1124F
    /* renamed from: a */
    public final int mo2221a() {
        int i8 = this.f25941p;
        if (i8 != this.f25939n) {
            this.f25941p = this.f25938m + i8;
            return i8;
        }
        if (!this.f25940o) {
            throw new NoSuchElementException();
        }
        this.f25940o = false;
        return i8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25940o;
    }
}
