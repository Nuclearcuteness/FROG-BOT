package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import p003A2.C0047P;
import p029D2.C0585z;
import p248c5.AbstractC6537b;
import p300i5.C8213r2;

/* renamed from: p.y */
/* loaded from: classes3.dex */
public class C10489y extends ImageView {

    /* renamed from: m */
    public final C0585z f44599m;

    /* renamed from: n */
    public final C0047P f44600n;

    /* renamed from: o */
    public boolean f44601o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10489y(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AbstractC10415S0.m16697a(context);
        this.f44601o = false;
        AbstractC10413R0.m16692a(this, getContext());
        C0585z c0585z = new C0585z(this);
        this.f44599m = c0585z;
        c0585z.m1439f(attributeSet, i8);
        C0047P c0047p = new C0047P(this);
        this.f44600n = c0047p;
        c0047p.m123u(attributeSet, i8);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            c0585z.m1435b();
        }
        C0047P c0047p = this.f44600n;
        if (c0047p != null) {
            c0047p.m104a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            return c0585z.m1437d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            return c0585z.m1438e();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C8213r2 c8213r2;
        C0047P c0047p = this.f44600n;
        if (c0047p == null || (c8213r2 = (C8213r2) c0047p.f107p) == null) {
            return null;
        }
        return (ColorStateList) c8213r2.f35179d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C8213r2 c8213r2;
        C0047P c0047p = this.f44600n;
        if (c0047p == null || (c8213r2 = (C8213r2) c0047p.f107p) == null) {
            return null;
        }
        return (PorterDuff.Mode) c8213r2.f35180e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f44600n.f106o).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            c0585z.m1441h();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            c0585z.m1442i(i8);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0047P c0047p = this.f44600n;
        if (c0047p != null) {
            c0047p.m104a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0047P c0047p = this.f44600n;
        if (c0047p != null && drawable != null && !this.f44601o) {
            c0047p.f105n = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0047p != null) {
            c0047p.m104a();
            if (this.f44601o) {
                return;
            }
            ImageView imageView = (ImageView) c0047p.f106o;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0047p.f105n);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i8) {
        super.setImageLevel(i8);
        this.f44601o = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i8) {
        C0047P c0047p = this.f44600n;
        if (c0047p != null) {
            ImageView imageView = (ImageView) c0047p.f106o;
            if (i8 != 0) {
                Drawable m11485D = AbstractC6537b.m11485D(imageView.getContext(), i8);
                if (m11485D != null) {
                    AbstractC10464l0.m16776a(m11485D);
                }
                imageView.setImageDrawable(m11485D);
            } else {
                imageView.setImageDrawable(null);
            }
            c0047p.m104a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0047P c0047p = this.f44600n;
        if (c0047p != null) {
            c0047p.m104a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            c0585z.m1446m(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0585z c0585z = this.f44599m;
        if (c0585z != null) {
            c0585z.m1447n(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0047P c0047p = this.f44600n;
        if (c0047p != null) {
            if (((C8213r2) c0047p.f107p) == null) {
                c0047p.f107p = new C8213r2(1);
            }
            C8213r2 c8213r2 = (C8213r2) c0047p.f107p;
            c8213r2.f35179d = colorStateList;
            c8213r2.f35178c = true;
            c0047p.m104a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0047P c0047p = this.f44600n;
        if (c0047p != null) {
            if (((C8213r2) c0047p.f107p) == null) {
                c0047p.f107p = new C8213r2(1);
            }
            C8213r2 c8213r2 = (C8213r2) c0047p.f107p;
            c8213r2.f35180e = mode;
            c8213r2.f35177b = true;
            c0047p.m104a();
        }
    }
}
