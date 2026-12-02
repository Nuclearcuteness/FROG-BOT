package p146R0;

import java.text.CharacterIterator;

/* renamed from: R0.k */
/* loaded from: classes3.dex */
public final class C3733k implements CharacterIterator {

    /* renamed from: m */
    public final CharSequence f13527m;

    /* renamed from: n */
    public final int f13528n;

    /* renamed from: o */
    public int f13529o = 0;

    public C3733k(CharSequence charSequence, int i8) {
        this.f13527m = charSequence;
        this.f13528n = i8;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i8 = this.f13529o;
        if (i8 == this.f13528n) {
            return (char) 65535;
        }
        return this.f13527m.charAt(i8);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f13529o = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f13528n;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f13529o;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i8 = this.f13528n;
        if (i8 == 0) {
            this.f13529o = i8;
            return (char) 65535;
        }
        int i9 = i8 - 1;
        this.f13529o = i9;
        return this.f13527m.charAt(i9);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i8 = this.f13529o + 1;
        this.f13529o = i8;
        int i9 = this.f13528n;
        if (i8 < i9) {
            return this.f13527m.charAt(i8);
        }
        this.f13529o = i9;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i8 = this.f13529o;
        if (i8 <= 0) {
            return (char) 65535;
        }
        int i9 = i8 - 1;
        this.f13529o = i9;
        return this.f13527m.charAt(i9);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i8) {
        if (i8 > this.f13528n || i8 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f13529o = i8;
        return current();
    }
}
