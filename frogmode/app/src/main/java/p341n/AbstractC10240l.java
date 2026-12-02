package p341n;

import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window;
import java.util.List;

/* renamed from: n.l */
/* loaded from: classes3.dex */
public abstract class AbstractC10240l {
    /* renamed from: a */
    public static void m16352a(Window.Callback callback, List<KeyboardShortcutGroup> list, Menu menu, int i8) {
        callback.onProvideKeyboardShortcuts(list, menu, i8);
    }
}
