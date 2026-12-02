package p251d;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* renamed from: d.z */
/* loaded from: classes3.dex */
public final class C6816z extends AbstractC6813w {

    /* renamed from: a */
    public final Field f27291a;

    /* renamed from: b */
    public final Field f27292b;

    /* renamed from: c */
    public final Field f27293c;

    public C6816z(Field field, Field field2, Field field3) {
        this.f27291a = field;
        this.f27292b = field2;
        this.f27293c = field3;
    }

    @Override // p251d.AbstractC6813w
    /* renamed from: a */
    public final boolean mo12137a(InputMethodManager inputMethodManager) {
        try {
            this.f27293c.set(inputMethodManager, null);
            return true;
        } catch (IllegalAccessException unused) {
            return false;
        }
    }

    @Override // p251d.AbstractC6813w
    /* renamed from: b */
    public final Object mo12138b(InputMethodManager inputMethodManager) {
        try {
            return this.f27291a.get(inputMethodManager);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    @Override // p251d.AbstractC6813w
    /* renamed from: c */
    public final View mo12139c(InputMethodManager inputMethodManager) {
        try {
            return (View) this.f27292b.get(inputMethodManager);
        } catch (ClassCastException | IllegalAccessException unused) {
            return null;
        }
    }
}
