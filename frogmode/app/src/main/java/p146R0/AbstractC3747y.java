package p146R0;

import android.text.Layout;
import p195W6.AbstractC5444k;

/* renamed from: R0.y */
/* loaded from: classes.dex */
public abstract class AbstractC3747y {

    /* renamed from: a */
    public static final Layout.Alignment f13559a;

    /* renamed from: b */
    public static final Layout.Alignment f13560b;

    static {
        Layout.Alignment[] values = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : values) {
            if (AbstractC5444k.m9023c(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (AbstractC5444k.m9023c(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f13559a = alignment;
        f13560b = alignment2;
    }
}
