;; Generated Code Do Not Modify
;; package org.allbinary.media.image

;; Shares image operations between the SWT and OpenGL implementations. 
(ns SwtOpenGLESImageBridge (:require-macros [JR]))

(JR/register 'SwtOpenGLESImageBridge nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SwtOpenGLESImageBridge)] (jinit_0 o) o))

    
(defn jm_addImage_2 [p_util p_image]
  (let [this nil l_util (volatile! p_util) l_image (volatile! p_image)]
        (JR/invoke @l_util :jm_addImage_1 @l_image)))

    
(defn jm_isCustomScaling_2 [p_util p_image]
  (let [this nil l_util (volatile! p_util) l_image (volatile! p_image)]
        (JR/invoke @l_util :jm_isCustomScaling_1 @l_image)))

    
(defn jm_getOpenGLESImage_1 [p_image]
  (let [this nil l_image (volatile! p_image)]
        @l_image))

    
(defn jm_getBitmapImage_1 [p_image]
  (let [this nil l_image (volatile! p_image)]
        (JR/invoke (JR/fget @l_image :openGLBitmap) :jm_getImage_0)))

    
(defn jm_asImage_1 [p_image]
  (let [this nil l_image (volatile! p_image)]
        @l_image))



