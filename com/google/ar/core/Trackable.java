package com.google.ar.core;

import java.util.Collection;

public interface Trackable {
   Anchor createAnchor(Pose var1);

   Collection<Anchor> getAnchors();

   TrackingState getTrackingState();
}
