package androidx.mediarouter.app;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.frogmode.skeleton.R;

/* renamed from: androidx.mediarouter.app.H */
/* loaded from: classes3.dex */
public final class C6241H extends AbstractC6238E {

    /* renamed from: x */
    public final TextView f25002x;

    /* renamed from: y */
    public final int f25003y;

    /* renamed from: z */
    public final /* synthetic */ C6245L f25004z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6241H(C6245L c6245l, View view) {
        super(c6245l.f25027l, view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
        this.f25004z = c6245l;
        this.f25002x = (TextView) view.findViewById(R.id.mr_group_volume_route_name);
        Resources resources = c6245l.f25027l.f25080z.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.mr_dynamic_volume_group_list_item_height, typedValue, true);
        this.f25003y = (int) typedValue.getDimension(displayMetrics);
    }
}
