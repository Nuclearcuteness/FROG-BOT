package p292h6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p003A2.C0047P;
import p129P.AbstractC3487a;
import p189W0.C5179E;
import p407v.AbstractC11375i;

/* renamed from: h6.g */
/* loaded from: classes3.dex */
public final class C7621g implements Iterator {

    /* renamed from: n */
    public String f31424n;

    /* renamed from: o */
    public final CharSequence f31425o;

    /* renamed from: p */
    public final C7617c f31426p;

    /* renamed from: r */
    public int f31428r;

    /* renamed from: s */
    public final /* synthetic */ C5179E f31429s;

    /* renamed from: m */
    public int f31423m = 2;

    /* renamed from: q */
    public int f31427q = 0;

    public C7621g(C5179E c5179e, C0047P c0047p, CharSequence charSequence) {
        this.f31429s = c5179e;
        this.f31426p = (C7617c) c0047p.f106o;
        this.f31428r = c0047p.f105n;
        this.f31425o = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i8 = this.f31423m;
        if (i8 == 4) {
            throw new IllegalStateException();
        }
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c == 0) {
            return true;
        }
        if (m18602c == 2) {
            return false;
        }
        this.f31423m = 4;
        int i9 = this.f31427q;
        while (true) {
            int i10 = this.f31427q;
            if (i10 == -1) {
                this.f31423m = 3;
                str = null;
                break;
            }
            C7616b c7616b = (C7616b) this.f31429s.f20878n;
            CharSequence charSequence = this.f31425o;
            int length = charSequence.length();
            AbstractC3487a.m6353t(i10, length);
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                if (c7616b.mo13196a(charSequence.charAt(i10))) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                i10 = charSequence.length();
                this.f31427q = -1;
            } else {
                this.f31427q = i10 + 1;
            }
            int i11 = this.f31427q;
            if (i11 == i9) {
                int i12 = i11 + 1;
                this.f31427q = i12;
                if (i12 > charSequence.length()) {
                    this.f31427q = -1;
                }
            } else {
                C7617c c7617c = this.f31426p;
                if (i9 < i10) {
                    charSequence.charAt(i9);
                    c7617c.getClass();
                }
                if (i10 > i9) {
                    charSequence.charAt(i10 - 1);
                    c7617c.getClass();
                }
                int i13 = this.f31428r;
                if (i13 == 1) {
                    i10 = charSequence.length();
                    this.f31427q = -1;
                    if (i10 > i9) {
                        charSequence.charAt(i10 - 1);
                        c7617c.getClass();
                    }
                } else {
                    this.f31428r = i13 - 1;
                }
                str = charSequence.subSequence(i9, i10).toString();
            }
        }
        this.f31424n = str;
        if (this.f31423m == 3) {
            return false;
        }
        this.f31423m = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f31423m = 2;
        String str = this.f31424n;
        this.f31424n = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
