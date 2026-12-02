package p341n;

import android.view.ActionMode;
import android.view.SearchEvent;
import android.view.Window;

/* renamed from: n.k */
/* loaded from: classes3.dex */
public abstract class AbstractC10239k {
    /* renamed from: a */
    public static boolean m16350a(Window.Callback callback, SearchEvent searchEvent) {
        return callback.onSearchRequested(searchEvent);
    }

    /* renamed from: b */
    public static ActionMode m16351b(Window.Callback callback, ActionMode.Callback callback2, int i8) {
        return callback.onWindowStartingActionMode(callback2, i8);
    }
}
