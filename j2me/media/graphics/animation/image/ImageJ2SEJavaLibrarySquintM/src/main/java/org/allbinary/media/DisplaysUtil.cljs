;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.media

(ns DisplaysUtil (:require-macros [JR]))

(JR/register 'DisplaysUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (DisplaysUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DisplaysUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (DisplaysUtil/jstatic_instance)))

    
(defn jm_getPrimaryScreenSize_0 [this]
  (let [ l_dimension (volatile! nil)]
        (vreset! l_dimension (JR/invoke (java.awt.Toolkit/getDefaultToolkit) :jm_getScreenSize_0))
        (Rectangle/jnew_3 (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO) (JR/fget @l_dimension :width) (JR/fget @l_dimension :height))))

    
(defn jm_getScreenSizesAsRectangleArray_0 [this]
  (let [ l_graphicsEnvironment (volatile! nil) l_graphicsDeviceArray (volatile! nil) l_graphicsDevice (volatile! nil) l_displayMode (volatile! nil) l_rectangle (volatile! nil) l_size (volatile! nil) l_rectangleArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_graphicsEnvironment (java.awt.GraphicsEnvironment/getLocalGraphicsEnvironment))
        (vreset! l_graphicsDeviceArray (JR/invoke @l_graphicsEnvironment :jm_getScreenDevices_0))
        (vreset! l_graphicsDevice nil)
        (vreset! l_displayMode nil)
        (vreset! l_rectangle nil)
        (vreset! l_size (JR/alen @l_graphicsDeviceArray))
        (vreset! l_rectangleArray (JR/anew "Object" 1 @l_size))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_graphicsDevice (JR/aget* @l_graphicsDeviceArray @l_index))
            (vreset! l_displayMode (JR/invoke @l_graphicsDevice :jm_getDisplayMode_0))
            (vreset! l_rectangle (Rectangle/jnew_3 (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO) (JR/invoke @l_displayMode :jm_getWidth_0) (JR/invoke @l_displayMode :jm_getHeight_0)))
            (JR/aset* @l_rectangleArray @l_index @l_rectangle)))
        @l_rectangleArray))



