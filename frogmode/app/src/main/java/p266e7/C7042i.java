package p266e7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: e7.i */
/* loaded from: classes.dex */
public final class C7042i implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final CharSequence f28375m;

    /* renamed from: n */
    public int f28376n;

    /* renamed from: o */
    public int f28377o;

    /* renamed from: p */
    public int f28378p;

    /* renamed from: q */
    public int f28379q;

    public C7042i(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "string");
        this.f28375m = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i8;
        int i9;
        int i10 = this.f28376n;
        if (i10 != 0) {
            return i10 == 1;
        }
        if (this.f28379q < 0) {
            this.f28376n = 2;
            return false;
        }
        CharSequence charSequence = this.f28375m;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i11 = this.f28377o; i11 < length2; i11++) {
            char charAt = charSequence.charAt(i11);
            if (charAt == '\n' || charAt == '\r') {
                i8 = (charAt == '\r' && (i9 = i11 + 1) < charSequence.length() && charSequence.charAt(i9) == '\n') ? 2 : 1;
                length = i11;
                this.f28376n = 1;
                this.f28379q = i8;
                this.f28378p = length;
                return true;
            }
        }
        i8 = -1;
        this.f28376n = 1;
        this.f28379q = i8;
        this.f28378p = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f28376n = 0;
        int i8 = this.f28378p;
        int i9 = this.f28377o;
        this.f28377o = this.f28379q + i8;
        return this.f28375m.subSequence(i9, i8).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
