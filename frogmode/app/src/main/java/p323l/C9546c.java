package p323l;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;
import p244c1.AbstractC6456k;

/* renamed from: l.c */
/* loaded from: classes3.dex */
public final class C9546c extends AbstractC6456k {

    /* renamed from: a */
    public final ObjectAnimator f40240a;

    /* renamed from: b */
    public final boolean f40241b;

    public C9546c(AnimationDrawable animationDrawable, boolean z8, boolean z9) {
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        int i8 = z8 ? numberOfFrames - 1 : 0;
        int i9 = z8 ? 0 : numberOfFrames - 1;
        C9547d c9547d = new C9547d();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        c9547d.f40243b = numberOfFrames2;
        int[] iArr = c9547d.f40242a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            c9547d.f40242a = new int[numberOfFrames2];
        }
        int[] iArr2 = c9547d.f40242a;
        int i10 = 0;
        for (int i11 = 0; i11 < numberOfFrames2; i11++) {
            int duration = animationDrawable.getDuration(z8 ? (numberOfFrames2 - i11) - 1 : i11);
            iArr2[i11] = duration;
            i10 += duration;
        }
        c9547d.f40244c = i10;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i8, i9);
        ofInt.setAutoCancel(true);
        ofInt.setDuration(c9547d.f40244c);
        ofInt.setInterpolator(c9547d);
        this.f40241b = z9;
        this.f40240a = ofInt;
    }

    @Override // p244c1.AbstractC6456k
    /* renamed from: A */
    public final void mo11143A() {
        this.f40240a.start();
    }

    @Override // p244c1.AbstractC6456k
    /* renamed from: B */
    public final void mo11144B() {
        this.f40240a.cancel();
    }

    @Override // p244c1.AbstractC6456k
    /* renamed from: i */
    public final boolean mo11145i() {
        return this.f40241b;
    }

    @Override // p244c1.AbstractC6456k
    /* renamed from: t */
    public final void mo11146t() {
        this.f40240a.reverse();
    }
}
