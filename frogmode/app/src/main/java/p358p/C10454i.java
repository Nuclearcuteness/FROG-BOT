package p358p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6689e;
import p349o.C10306b;

/* renamed from: p.i */
/* loaded from: classes3.dex */
public final class C10454i extends C10489y implements InterfaceC10460k {

    /* renamed from: p */
    public final /* synthetic */ C10457j f44481p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10454i(C10457j c10457j, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f44481p = c10457j;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC6689e.m11953V(this, getContentDescription());
        setOnTouchListener(new C10306b(this, this));
    }

    @Override // p358p.InterfaceC10460k
    /* renamed from: b */
    public final boolean mo10113b() {
        return false;
    }

    @Override // p358p.InterfaceC10460k
    /* renamed from: c */
    public final boolean mo10114c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f44481p.m16757l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i8, int i9, int i10, int i11) {
        boolean frame = super.setFrame(i8, i9, i10, i11);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
