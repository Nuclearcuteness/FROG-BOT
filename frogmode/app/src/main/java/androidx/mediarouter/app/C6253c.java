package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.io.IOException;
import java.util.ArrayList;
import p248c5.AbstractC6537b;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.c */
/* loaded from: classes3.dex */
public final class C6253c extends ArrayAdapter implements AdapterView.OnItemClickListener {

    /* renamed from: m */
    public final LayoutInflater f25115m;

    /* renamed from: n */
    public final Drawable f25116n;

    /* renamed from: o */
    public final Drawable f25117o;

    /* renamed from: p */
    public final Drawable f25118p;

    /* renamed from: q */
    public final Drawable f25119q;

    public C6253c(Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.f25115m = LayoutInflater.from(context);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
        this.f25116n = AbstractC6537b.m11485D(context, obtainStyledAttributes.getResourceId(0, 0));
        this.f25117o = AbstractC6537b.m11485D(context, obtainStyledAttributes.getResourceId(1, 0));
        this.f25118p = AbstractC6537b.m11485D(context, obtainStyledAttributes.getResourceId(2, 0));
        this.f25119q = AbstractC6537b.m11485D(context, obtainStyledAttributes.getResourceId(3, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r0 != null) goto L31;
     */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getView(int i8, View view, ViewGroup viewGroup) {
        Drawable createFromStream;
        if (view == null) {
            view = this.f25115m.inflate(R.layout.mr_chooser_list_item, viewGroup, false);
        }
        C12066A c12066a = (C12066A) getItem(i8);
        TextView textView = (TextView) view.findViewById(R.id.mr_chooser_route_name);
        TextView textView2 = (TextView) view.findViewById(R.id.mr_chooser_route_desc);
        textView.setText(c12066a.f50910d);
        String str = c12066a.f50911e;
        int i9 = c12066a.f50914h;
        if ((i9 == 2 || i9 == 1) && !TextUtils.isEmpty(str)) {
            textView.setGravity(80);
            textView2.setVisibility(0);
            textView2.setText(str);
        } else {
            textView.setGravity(16);
            textView2.setVisibility(8);
            textView2.setText("");
        }
        view.setEnabled(c12066a.f50913g);
        ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
        if (imageView != null) {
            Uri uri = c12066a.f50912f;
            if (uri != null) {
                try {
                    createFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(uri), null);
                } catch (IOException e3) {
                    Log.w("MediaRouteChooserDialog", "Failed to load " + uri, e3);
                }
            }
            int i10 = c12066a.f50919m;
            createFromStream = i10 != 1 ? i10 != 2 ? c12066a.m19228e() ? this.f25119q : this.f25116n : this.f25118p : this.f25117o;
            imageView.setImageDrawable(createFromStream);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i8) {
        return ((C12066A) getItem(i8)).f50913g;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        C12066A c12066a = (C12066A) getItem(i8);
        if (c12066a.f50913g) {
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_chooser_route_progress_bar);
            if (imageView != null && progressBar != null) {
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
            }
            c12066a.m19235l();
        }
    }
}
