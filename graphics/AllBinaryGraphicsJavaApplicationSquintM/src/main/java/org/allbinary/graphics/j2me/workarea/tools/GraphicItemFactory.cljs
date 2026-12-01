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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns GraphicItemFactory (:require-macros [JR]))

(JR/register 'GraphicItemFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GraphicItemFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :graphicItems nil)
  (JR/fdefault this :DEFAULT nil)
    (JR/fset this :DEFAULT (SelectionToolFactory/jnew_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GraphicItemFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :graphicItems (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke (JR/fget this :graphicItems) :jm_put_2 (JR/scall 'LinesGraphicItem :jm_getStaticName_0) (LinesGraphicItemFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GraphicItemFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLjava_lang_String_ [this p_itemName]
  (let [ l_itemName (volatile! p_itemName) l_graphicsItemInterfaceFactoryInterface (volatile! nil)]
        (vreset! l_graphicsItemInterfaceFactoryInterface (JR/invoke (JR/fget this :graphicItems) :jm_get_1 @l_itemName))
        (if (nil? @l_graphicsItemInterfaceFactoryInterface)
            (do
            (vreset! l_graphicsItemInterfaceFactoryInterface (JR/fget this :DEFAULT))))
        @l_graphicsItemInterfaceFactoryInterface))
(JR/signature 'GraphicItemFactory :jm_getInstance_1 "Ljava/lang/String;" 'jm_getInstance_1_oLjava_lang_String_)

(declare jm_getInstance_1_oLjava_lang_String_ jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Ljava/lang/String;" jm_getInstance_1_oLjava_lang_String_]["Lorg/allbinary/util/BasicArrayList;" jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_]] (rest jargs) jargs))

    
(defn jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_ [this p_graphicItemNodeList]
  (let [ l_graphicItemNodeList (volatile! p_graphicItemNodeList) l_numberOfItems (volatile! nil) l_graphicItemHashMap (volatile! nil) l_graphicItem (volatile! nil) l_index (volatile! nil)]
        (vreset! l_numberOfItems (JR/invoke @l_graphicItemNodeList :jm_size_0))
        (vreset! l_graphicItemHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "MENUEVENT"))
            (do
            nil))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfItems) (do (JR/vinc l_index 1 :int false))
            (vreset! l_graphicItem (JR/scall 'GraphicItemBuilder :jm_getInstance_1 (JR/invoke @l_graphicItemNodeList :jm_get_1 @l_index)))
            (JR/invoke @l_graphicItemHashMap :jm_put_2 (JR/invoke @l_graphicItem :jm_getTreeNode_0) @l_graphicItem)))
        @l_graphicItemHashMap))
(JR/signature 'GraphicItemFactory :jm_getInstance_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getInstance_1_oLorg_allbinary_util_BasicArrayList_)



