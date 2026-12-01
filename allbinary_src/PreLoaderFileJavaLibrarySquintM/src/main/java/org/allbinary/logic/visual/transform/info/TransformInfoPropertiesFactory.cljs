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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoPropertiesFactory (:require-macros [JR]))

(JR/register 'TransformInfoPropertiesFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoPropertiesFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoPropertiesFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoPropertiesFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_node]
  (let [ l_node (volatile! p_node) l_transformInfoChildNodeList (volatile! nil) l_transformInfoData (volatile! nil) l_attributes (volatile! nil) l_attrNode (volatile! nil) l_name (volatile! nil) l_labelNode (volatile! nil) l_label (volatile! nil) l_descriptionNode (volatile! nil) l_description (volatile! nil) l_objectFileNode (volatile! nil) l_objectFileName (volatile! nil) l_objectConfigFileNode (volatile! nil) l_objectConfigFileName (volatile! nil) l_templateFileNode (volatile! nil) l_templateFileName (volatile! nil) l_transformInfoProperties (volatile! nil)]
        (vreset! l_transformInfoChildNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_attributes (JR/invoke @l_node :jm_getAttributes_0))
        (vreset! l_attrNode (JR/invoke @l_attributes :jm_getNamedItem_1 (JR/fget @l_transformInfoData :NAME)))
        (vreset! l_name (JR/invoke @l_attrNode :jm_getValue_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT)) (JR/s " View Name: "))) (JR/s @l_name)) this "toTransformInfoPropertiesHashMap()")))
        (vreset! l_labelNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget @l_transformInfoData :LABEL) @l_transformInfoChildNodeList))
        (vreset! l_label (JR/scall 'DomNodeHelper :jm_getTextNodesValue_1 @l_labelNode))
        (if (nil? @l_label)
            (do
            (vreset! l_label @l_name)))
        (vreset! l_descriptionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :DESCRIPTION) @l_transformInfoChildNodeList))
        (vreset! l_description (JR/scall 'DomNodeHelper :jm_getTextNodesValue_1 @l_descriptionNode))
        (vreset! l_objectFileNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :OBJECTFILENAME) @l_transformInfoChildNodeList))
        (vreset! l_objectFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_objectFileNode))
        (vreset! l_objectConfigFileNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME) @l_transformInfoChildNodeList))
        (vreset! l_objectConfigFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_objectConfigFileNode))
        (vreset! l_templateFileNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_transformInfoData :TEMPLATEFILENAME) @l_transformInfoChildNodeList))
        (vreset! l_templateFileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_templateFileNode))
        (vreset! l_transformInfoProperties (TransformInfoProperties/jnew_6 @l_name @l_label @l_description @l_objectFileName @l_objectConfigFileName @l_templateFileName))
        @l_transformInfoProperties))
(JR/signature 'TransformInfoPropertiesFactory :jm_getInstance_1 "Lorg/w3c/dom/Node;" 'jm_getInstance_1)



