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
;; package javax.microedition.lcdui

;;PlatformNullImageJavaLibrary
(ns PlatformImage (:require-macros [JR]))

(JR/register 'PlatformImage nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PlatformImage)] (jinit_0 o) o))

    
(defn jm_getImage_1 [this p_graphicsSurface2]
  (let [ l_graphicsSurface2 p_graphicsSurface2]
        (JR/sget 'NullImage "NULL_IMAGE")))
(JR/signature 'PlatformImage :jm_getImage_1 "Ljava/lang/Object;" 'jm_getImage_1)

    
(defn jm_getSurfaceWidth_2 [this p_graphicsSurface2 p_width]
  (let [ l_graphicsSurface2 p_graphicsSurface2 l_width p_width]
        l_width))
(JR/signature 'PlatformImage :jm_getSurfaceWidth_2 "Ljava/lang/Object;I" 'jm_getSurfaceWidth_2)

    
(defn jm_getSurfaceHeight_2 [this p_graphicsSurface2 p_height]
  (let [ l_graphicsSurface2 p_graphicsSurface2 l_height p_height]
        l_height))
(JR/signature 'PlatformImage :jm_getSurfaceHeight_2 "Ljava/lang/Object;I" 'jm_getSurfaceHeight_2)

    
(defn jm_getWidth_2 [this p_image p_width]
  (let [ l_image p_image l_width p_width]
        l_width))
(JR/signature 'PlatformImage :jm_getWidth_2 "Ljavax/microedition/lcdui/Image;I" 'jm_getWidth_2)

    
(defn jm_getHeight_2 [this p_image p_height]
  (let [ l_image p_image l_height p_height]
        l_height))
(JR/signature 'PlatformImage :jm_getHeight_2 "Ljavax/microedition/lcdui/Image;I" 'jm_getHeight_2)

    
(defn jm_getGraphics_4 [this p_graphicsSurface p_width p_height p_image]
  (let [ l_graphicsSurface p_graphicsSurface l_width p_width l_height p_height l_image p_image]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PlatformImage :jm_getGraphics_4 "Ljava/lang/Object;IILjavax/microedition/lcdui/Image;" 'jm_getGraphics_4)

    
(defn jm_drawImage_6 [this p_image p_x p_y p_anchor p_g2 p_g]
  (let [ l_image p_image l_x p_x l_y p_y l_anchor p_anchor l_g2 p_g2 l_g p_g]
        nil))
(JR/signature 'PlatformImage :jm_drawImage_6 "Ljavax/microedition/lcdui/Image;IIILjavax/microedition/lcdui/Graphics;Ljava/lang/Object;" 'jm_drawImage_6)

    
(defn jm_drawRegion_10 [this p_image p_x_src p_y_src p_width p_height p_transform p_x_dst p_y_dst p_anchor p_g]
  (let [ l_image p_image l_x_src p_x_src l_y_src p_y_src l_width p_width l_height p_height l_transform p_transform l_x_dst p_x_dst l_y_dst p_y_dst l_anchor p_anchor l_g p_g]
        nil))
(JR/signature 'PlatformImage :jm_drawRegion_10 "Ljavax/microedition/lcdui/Image;IIIIIIIILjavax/microedition/lcdui/Graphics;" 'jm_drawRegion_10)

    
(defn jm_getRGB_8 [this p_argb p_offset p_scanlength p_x p_y p_width p_height p_image]
  (let [ l_argb p_argb l_offset p_offset l_scanlength p_scanlength l_x p_x l_y p_y l_width p_width l_height p_height l_image p_image]
        nil))
(JR/signature 'PlatformImage :jm_getRGB_8 "[IIIIIIILjavax/microedition/lcdui/Image;" 'jm_getRGB_8)

    
(defn jm_setRGB_8 [this p_argb p_offset p_scanlength p_x p_y p_width p_height p_image]
  (let [ l_argb p_argb l_offset p_offset l_scanlength p_scanlength l_x p_x l_y p_y l_width p_width l_height p_height l_image p_image]
        nil))
(JR/signature 'PlatformImage :jm_setRGB_8 "[IIIIIIILjavax/microedition/lcdui/Image;" 'jm_setRGB_8)

    
(defn jm_getData_1 [this p_image]
  (let [ l_image p_image]
        (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_INT_ARRAY)))
(JR/signature 'PlatformImage :jm_getData_1 "Ljavax/microedition/lcdui/Image;" 'jm_getData_1)



