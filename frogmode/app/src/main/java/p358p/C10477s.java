package p358p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.lang.reflect.Field;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p307j1.AbstractC8894f;
import p335m2.C10127h;
import p394t1.AbstractC10914J;

/* renamed from: p.s */
/* loaded from: classes3.dex */
public final class C10477s {

    /* renamed from: a */
    public ColorStateList f44551a = null;

    /* renamed from: b */
    public PorterDuff.Mode f44552b = null;

    /* renamed from: c */
    public boolean f44553c = false;

    /* renamed from: d */
    public boolean f44554d = false;

    /* renamed from: e */
    public boolean f44555e;

    /* renamed from: f */
    public final TextView f44556f;

    public /* synthetic */ C10477s(TextView textView) {
        this.f44556f = textView;
    }

    /* renamed from: a */
    public void m16787a() {
        Drawable drawable;
        int i8 = Build.VERSION.SDK_INT;
        CompoundButton compoundButton = (CompoundButton) this.f44556f;
        if (i8 >= 23) {
            drawable = AbstractC8894f.m14767c(compoundButton);
        } else {
            if (!AbstractC6581D.f26757b) {
                try {
                    Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                    AbstractC6581D.f26756a = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e3) {
                    Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e3);
                }
                AbstractC6581D.f26757b = true;
            }
            Field field = AbstractC6581D.f26756a;
            if (field != null) {
                try {
                    drawable = (Drawable) field.get(compoundButton);
                } catch (IllegalAccessException e8) {
                    Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e8);
                    AbstractC6581D.f26756a = null;
                }
            }
            drawable = null;
        }
        if (drawable != null) {
            if (this.f44553c || this.f44554d) {
                Drawable mutate = AbstractC6437i.m11028R(drawable).mutate();
                if (this.f44553c) {
                    mutate.setTintList(this.f44551a);
                }
                if (this.f44554d) {
                    mutate.setTintMode(this.f44552b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    /* renamed from: b */
    public void m16788b() {
        C10475r c10475r = (C10475r) this.f44556f;
        Drawable checkMarkDrawable = c10475r.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f44553c || this.f44554d) {
                Drawable mutate = AbstractC6437i.m11028R(checkMarkDrawable).mutate();
                if (this.f44553c) {
                    mutate.setTintList(this.f44551a);
                }
                if (this.f44554d) {
                    mutate.setTintMode(this.f44552b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(c10475r.getDrawableState());
                }
                c10475r.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m16789c(AttributeSet attributeSet, int i8) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f44556f;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC7721a.f31579m;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr, i8);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        AbstractC10914J.m17773g(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) m16219C.f43375o, i8);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC6537b.m11485D(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(m16219C.m16243v(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(AbstractC10464l0.m16777b(typedArray.getInt(3, -1), null));
                }
                m16219C.m16223D();
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC6537b.m11485D(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            m16219C.m16223D();
        } catch (Throwable th) {
            m16219C.m16223D();
            throw th;
        }
    }
}
