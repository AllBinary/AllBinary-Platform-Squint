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
;; package views

(ns HttpComponentView (:require-macros [JR]))

(JR/register 'HttpComponentView 'TransformInfoHttpComposite '[TransformInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :domNodeInterfaceVector nil)
  (JR/fdefault this :transformDocumentInterface nil)
  (JR/fdefault this :NO_TYPE 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
    (JR/fset this :NO_TYPE 0)
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (TransformInfoHttpComposite/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/fset this :domNodeInterfaceVector (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_setTransformDocumentInterface_1 (JR/scall 'TransformHttpRequestDocumentFactory :jm_getInstance_2 (JR/invoke this :jm_getPageContext_0) (JR/invoke this :jm_getWeblisketSession_0))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'HttpComponentView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getTypeId_0 [this]
  (let []
        (JR/fget this :NO_TYPE)))

    
(defn jm_getTransformDocumentInterface_0 [this]
  (let []
        (JR/fget this :transformDocumentInterface)))

    
(defn jm_setTransformDocumentInterface_1 [this p_transformDocumentInterface]
  (let [ l_transformDocumentInterface (volatile! p_transformDocumentInterface)]
        (JR/fset this :transformDocumentInterface @l_transformDocumentInterface)))
(JR/signature 'HttpComponentView :jm_setTransformDocumentInterface_1 "Lorg/allbinary/logic/visual/transform/data/TransformDocumentInterface;" 'jm_setTransformDocumentInterface_1)

    
(defn jm_addDomNodeInterface_1 [this p_domNodeInterface]
  (let [ l_domNodeInterface (volatile! p_domNodeInterface)]
        (JR/invoke (JR/fget this :domNodeInterfaceVector) :jm_add_1 @l_domNodeInterface)))
(JR/signature 'HttpComponentView :jm_addDomNodeInterface_1 "Lorg/allbinary/data/tree/dom/DomNodeInterface;" 'jm_addDomNodeInterface_1)

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_size (volatile! nil) l_domNodeInterface (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_size (JR/invoke (JR/fget this :domNodeInterfaceVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_domNodeInterface (JR/invoke (JR/fget this :domNodeInterfaceVector) :jm_get_1 @l_index))
                (JR/invoke (JR/invoke (JR/fget this :transformDocumentInterface) :jm_getBaseNode_0) :jm_appendChild_1 (JR/invoke @l_domNodeInterface :jm_toXmlNode_1 (JR/invoke (JR/fget this :transformDocumentInterface) :jm_getDoc_0)))))
            (JR/jreturn (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getDoc_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlDoc()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_getDoc_0 [this]
  (let [ l_document (volatile! nil) l_node (volatile! nil) l_dataNode (volatile! nil)]
        (vreset! l_document (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getDataDocument_0))
        (vreset! l_node (JR/scall 'DomNodeHelper :jm_getFirstChildElement_1 @l_document))
        (if (some? @l_node)
            (do
            (vreset! l_dataNode (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getDoc_0) :jm_importNode_2 @l_node true))
            (if (some? @l_dataNode)
                (do
                (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getBaseNode_0) :jm_appendChild_1 @l_dataNode)))))
        (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getDoc_0)))

    
(defn jm_view_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_toXmlDoc_0)
            (vreset! l_success (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke this :jm_getDoc_0)))
            (vreset! l_result (JR/invoke (BasicTransformer/jnew_2 (JR/fget this :abeClientInformation) (JR/invoke this :jm_getTransformInfoInterface_0)) :jm_translate_1 @l_success))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'TransformInfoHttpComposite this :jm_getTransformInfoInterface_0)))



