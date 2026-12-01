;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.layer.item

(ns LayerInterfaceFactoryImageItem (:require-macros [JR]))

(JR/register 'LayerInterfaceFactoryImageItem 'ABCustomImageItem '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :animationArray nil)
  (JR/fdefault this :layerInterfaceFactoryInterface nil)
  this)

    
(defn jinit_7 [this p_label p_img p_layout p_altText p_basicColor p_animationArray p_layerInterfaceFactoryInterface]
  (let [ l_label (volatile! p_label) l_img (volatile! p_img) l_layout (volatile! p_layout) l_altText (volatile! p_altText) l_basicColor (volatile! p_basicColor) l_animationArray (volatile! p_animationArray) l_layerInterfaceFactoryInterface (volatile! p_layerInterfaceFactoryInterface)]
        (ABCustomImageItem/jinit_6 this @l_label @l_img @l_layout @l_altText @l_basicColor 0) (jinitfields this)
        (JR/fset this :animationArray @l_animationArray)
        (JR/fset this :layerInterfaceFactoryInterface @l_layerInterfaceFactoryInterface))
  this)

(defn jnew_7 [p_label p_img p_layout p_altText p_basicColor p_animationArray p_layerInterfaceFactoryInterface ]
  (let [o (JR/alloc 'LayerInterfaceFactoryImageItem)] (jinit_7 o p_label p_img p_layout p_altText p_basicColor p_animationArray p_layerInterfaceFactoryInterface) o))

    
(defn jm_getLayerInterfaceFactoryInterface_0 [this]
  (let []
        (JR/fget this :layerInterfaceFactoryInterface)))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_index (volatile! nil)]
        (JR/invoke-super 'ABCustomImageItem this :jm_paintXY_3 @l_graphics @l_x @l_y)
        (do (vreset! l_index (JR/alen (JR/fget this :animationArray)))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (JR/invoke (JR/aget* (JR/fget this :animationArray) @l_index) :jm_paintXY_3 @l_graphics @l_x @l_y)))))
(JR/signature 'LayerInterfaceFactoryImageItem :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



