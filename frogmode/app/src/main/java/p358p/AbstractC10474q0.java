package p358p;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: p.q0 */
/* loaded from: classes3.dex */
public abstract class AbstractC10474q0 {

    /* renamed from: a */
    public static final Field f44534a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
        f44534a = field;
    }
}
