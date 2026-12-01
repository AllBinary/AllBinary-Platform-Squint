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
;; package views.admin.customizers

(ns CustomizersView (:require-macros [JR]))

(JR/register 'CustomizersView 'HttpStoreComponentView '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :customizersVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :customizersVector (JR/invoke (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0) :jm_getNames_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'CustomizersView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_unsortedCustomizerViewVector (volatile! nil) l_size (volatile! nil) l_viewName (volatile! nil) l_index (volatile! nil) l_objectArray (volatile! nil) l_viewNameNode (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'TransformTemplateCustomizersData "NAME")))
            (vreset! l_unsortedCustomizerViewVector (BasicArrayListD/jnew_0))
            (vreset! l_size (JR/invoke (JR/fget this :customizersVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_viewName (JR/invoke (JR/fget this :customizersVector) :jm_get_1 @l_index))
                (if (and (and (and (> (JR/invoke @l_viewName :jm_indexOf_1 (JR/sget 'CustomizerTransformInfoData "NAME")) 0) (> (JR/invoke @l_viewName :jm_indexOf_1 (JR/sget 'GLOBALS2 "EDIT")) 0)) (> (JR/invoke @l_viewName :jm_indexOf_1 (JR/fget (JR/scall 'BodyData :jm_getInstance_0) :VIEWNAMEKEY)) 0)) (> (JR/invoke @l_viewName :jm_indexOf_1 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :VIEWNAMEKEY)) 0))
                    (do
                    (JR/invoke @l_unsortedCustomizerViewVector :jm_add_1 @l_viewName)))))
            (vreset! l_objectArray (JR/invoke @l_unsortedCustomizerViewVector :jm_toArray_0))
            (java.util.Arrays/sort @l_objectArray (StringComparator/jnew_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_objectArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_viewName (JR/aget* @l_objectArray @l_index))
                (vreset! l_viewNameNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_4 @l_document (JR/sget 'TransformTemplateCustomizerData "NAME") @l_viewName (JR/invoke (JR/scall 'TransformTemplateCustomizerUtil :jm_getInstance_0) :jm_getPageNameHack_2 @l_viewName (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0))))
                (JR/invoke @l_node :jm_appendChild_1 @l_viewNameNode)))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'CustomizersView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



