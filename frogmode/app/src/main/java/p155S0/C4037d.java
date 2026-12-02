package p155S0;

import java.text.BreakIterator;
import p058G5.AbstractC1302e;

/* renamed from: S0.d */
/* loaded from: classes3.dex */
public final class C4037d extends AbstractC1302e {

    /* renamed from: w */
    public final BreakIterator f14813w;

    public C4037d(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f14813w = characterInstance;
    }

    @Override // p058G5.AbstractC1302e
    /* renamed from: O */
    public final int mo2745O(int i8) {
        return this.f14813w.following(i8);
    }

    @Override // p058G5.AbstractC1302e
    /* renamed from: Q */
    public final int mo2746Q(int i8) {
        return this.f14813w.preceding(i8);
    }
}
