package p132P3;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import p003A2.C0047P;

/* renamed from: P3.j */
/* loaded from: classes3.dex */
public final class C3502j extends AbstractC3505m {

    /* renamed from: d */
    public C0047P f12701d;

    /* renamed from: e */
    public float f12702e;

    /* renamed from: f */
    public C0047P f12703f;

    /* renamed from: g */
    public float f12704g;

    /* renamed from: h */
    public float f12705h;

    /* renamed from: i */
    public float f12706i;

    /* renamed from: j */
    public float f12707j;

    /* renamed from: k */
    public float f12708k;

    /* renamed from: l */
    public Paint.Cap f12709l;

    /* renamed from: m */
    public Paint.Join f12710m;

    /* renamed from: n */
    public float f12711n;

    @Override // p132P3.AbstractC3504l
    /* renamed from: a */
    public final boolean mo6498a() {
        return this.f12703f.m115m() || this.f12701d.m115m();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p132P3.AbstractC3504l
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo6499b(int[] iArr) {
        boolean z8;
        C0047P c0047p;
        C0047P c0047p2 = this.f12703f;
        boolean z9 = false;
        if (c0047p2.m115m()) {
            ColorStateList colorStateList = (ColorStateList) c0047p2.f107p;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != c0047p2.f105n) {
                c0047p2.f105n = colorForState;
                z8 = true;
                c0047p = this.f12701d;
                if (c0047p.m115m()) {
                    ColorStateList colorStateList2 = (ColorStateList) c0047p.f107p;
                    int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                    if (colorForState2 != c0047p.f105n) {
                        c0047p.f105n = colorForState2;
                        z9 = true;
                    }
                }
                return z8 | z9;
            }
        }
        z8 = false;
        c0047p = this.f12701d;
        if (c0047p.m115m()) {
        }
        return z8 | z9;
    }

    public float getFillAlpha() {
        return this.f12705h;
    }

    public int getFillColor() {
        return this.f12703f.f105n;
    }

    public float getStrokeAlpha() {
        return this.f12704g;
    }

    public int getStrokeColor() {
        return this.f12701d.f105n;
    }

    public float getStrokeWidth() {
        return this.f12702e;
    }

    public float getTrimPathEnd() {
        return this.f12707j;
    }

    public float getTrimPathOffset() {
        return this.f12708k;
    }

    public float getTrimPathStart() {
        return this.f12706i;
    }

    public void setFillAlpha(float f8) {
        this.f12705h = f8;
    }

    public void setFillColor(int i8) {
        this.f12703f.f105n = i8;
    }

    public void setStrokeAlpha(float f8) {
        this.f12704g = f8;
    }

    public void setStrokeColor(int i8) {
        this.f12701d.f105n = i8;
    }

    public void setStrokeWidth(float f8) {
        this.f12702e = f8;
    }

    public void setTrimPathEnd(float f8) {
        this.f12707j = f8;
    }

    public void setTrimPathOffset(float f8) {
        this.f12708k = f8;
    }

    public void setTrimPathStart(float f8) {
        this.f12706i = f8;
    }
}
