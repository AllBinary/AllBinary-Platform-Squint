;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;; 
;; Generated Code Do Not Modify
;; package org.allbinary.media.image

(ns AndroidImageUtil (:require-macros [JR]))

(JR/register 'AndroidImageUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AndroidImageUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidImageUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AndroidImageUtil/jstatic_instance)))

    
(defn jm_paintBitmap_3 [this p_bitmap p_originalBitmap p_paint]
  (let [ l_bitmap (volatile! p_bitmap) l_originalBitmap (volatile! p_originalBitmap) l_paint (volatile! p_paint) l_canvas (volatile! nil)]
        (JR/invoke @l_bitmap :jm_eraseColor_1 (JR/sget 'Color "TRANSPARENT"))
        (vreset! l_canvas (Canvas/jnew_0))
        (JR/invoke @l_canvas :jm_setBitmap_1 @l_bitmap)
        (JR/invoke @l_canvas :jm_drawBitmap_4 @l_originalBitmap 0.0 0.0 @l_paint)))
(JR/signature 'AndroidImageUtil :jm_paintBitmap_3 "Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Paint;" 'jm_paintBitmap_3)

    
(defn jm_paint_3 [this p_image p_originalImage p_paint]
  (let [ l_image (volatile! p_image) l_originalImage (volatile! p_originalImage) l_paint (volatile! p_paint) l_androidImage (volatile! nil) l_canvas (volatile! nil) l_originalAndroidImage (volatile! nil)]
        (vreset! l_androidImage @l_image)
        (JR/invoke (JR/invoke @l_androidImage :jm_getBitmap_0) :jm_eraseColor_1 (JR/sget 'Color "TRANSPARENT"))
        (vreset! l_canvas (JR/invoke @l_androidImage :jm_getCanvas_0))
        (vreset! l_originalAndroidImage @l_originalImage)
        (JR/invoke @l_canvas :jm_drawBitmap_4 (JR/invoke @l_originalAndroidImage :jm_getBitmap_0) 0.0 0.0 @l_paint)))
(JR/signature 'AndroidImageUtil :jm_paint_3 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;Landroid/graphics/Paint;" 'jm_paint_3)

    
(defn jm_rotate_4 [this p_image p_originalImage p_matrix p_paint]
  (let [ l_image (volatile! p_image) l_originalImage (volatile! p_originalImage) l_matrix (volatile! p_matrix) l_paint (volatile! p_paint) l_androidImage (volatile! nil) l_canvas (volatile! nil) l_originalAndroidImage (volatile! nil)]
        (vreset! l_androidImage @l_image)
        (JR/invoke (JR/invoke @l_androidImage :jm_getBitmap_0) :jm_eraseColor_1 (JR/sget 'Color "TRANSPARENT"))
        (vreset! l_canvas (JR/invoke @l_androidImage :jm_getCanvas_0))
        (JR/invoke @l_canvas :jm_concat_1 @l_matrix)
        (vreset! l_originalAndroidImage @l_originalImage)
        (JR/invoke @l_canvas :jm_drawBitmap_4 (JR/invoke @l_originalAndroidImage :jm_getBitmap_0) 0.0 0.0 @l_paint)))
(JR/signature 'AndroidImageUtil :jm_rotate_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;Landroid/graphics/Matrix;Landroid/graphics/Paint;" 'jm_rotate_4)



