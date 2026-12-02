package p358p;

import android.content.res.Resources;
import android.widget.ThemedSpinnerAdapter;
import p304j$.util.Objects;

/* renamed from: p.I */
/* loaded from: classes3.dex */
public abstract class AbstractC10395I {
    /* renamed from: a */
    public static void m16663a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
        if (Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
            return;
        }
        themedSpinnerAdapter.setDropDownViewTheme(theme);
    }
}
