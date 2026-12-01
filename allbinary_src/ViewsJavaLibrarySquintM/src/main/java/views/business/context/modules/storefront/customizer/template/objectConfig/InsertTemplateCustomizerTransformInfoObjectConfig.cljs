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
;; package views.business.context.modules.storefront.customizer.template.objectConfig

(ns InsertTemplateCustomizerTransformInfoObjectConfig (:require-macros [JR]))

(JR/register 'InsertTemplateCustomizerTransformInfoObjectConfig 'NoTemplateTransformInfoObjectConfig '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (NoTemplateTransformInfoObjectConfig/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'InsertTemplateCustomizerTransformInfoObjectConfig)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2 [this p_transformInfoInterface p_document]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document)]
        (NoTemplateTransformInfoObjectConfig/jinit_2 this @l_transformInfoInterface @l_document) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_2 [p_transformInfoInterface p_document ]
  (let [o (JR/alloc 'InsertTemplateCustomizerTransformInfoObjectConfig)] (jinit_2 o p_transformInfoInterface p_document) o))

    
(defn jinit_3 [this p_transformInfoInterface p_name p_type]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_name (volatile! p_name) l_type (volatile! p_type)]
        (NoTemplateTransformInfoObjectConfig/jinit_3 this @l_transformInfoInterface @l_name @l_type) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_3 [p_transformInfoInterface p_name p_type ]
  (let [o (JR/alloc 'InsertTemplateCustomizerTransformInfoObjectConfig)] (jinit_3 o p_transformInfoInterface p_name p_type) o))

    
(defn jm_set_1 [this p_aParentViewName]
  (let [ l_aParentViewName (volatile! p_aParentViewName) l_document (volatile! nil) l_parentComponentsNodeList (volatile! nil) l_objectConfigNode (volatile! nil) l_parentComponentsNode (volatile! nil) l_transformInfoDomNodeView (volatile! nil) l_componentNode (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Setting: ") (JR/s @l_aParentViewName)) this "set()")))
        (vreset! l_document (JR/invoke this :jm_toXmlDoc_0))
        (vreset! l_parentComponentsNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :NAME)))
        (if (and (some? @l_parentComponentsNodeList) (> (JR/invoke @l_parentComponentsNodeList :jm_getLength_0) 0))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Replacing" this "set()")))
            (vreset! l_componentNode (JR/invoke (JR/invoke (JR/invoke @l_parentComponentsNodeList :jm_item_1 0) :jm_getChildNodes_0) :jm_item_1 0))
            (if (some? @l_componentNode)
                (do
                (JR/invoke @l_document :jm_removeChild_1 @l_componentNode)))
            (JR/invoke (JR/invoke @l_parentComponentsNodeList :jm_item_1 0) :jm_appendChild_1 (JR/invoke (TransformInfoDomNodeView/jnew_1 @l_aParentViewName) :jm_toXmlNode_1 @l_document)))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Setting" this "set()")))
            (vreset! l_objectConfigNode (JR/invoke (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)) :jm_item_1 0))
            (vreset! l_parentComponentsNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :NAME)))
            (JR/invoke @l_objectConfigNode :jm_appendChild_1 @l_parentComponentsNode)
            (vreset! l_transformInfoDomNodeView (TransformInfoDomNodeView/jnew_1 @l_aParentViewName))
            (JR/invoke @l_parentComponentsNode :jm_appendChild_1 (JR/invoke @l_transformInfoDomNodeView :jm_toXmlNode_1 @l_document))))))
(JR/signature 'InsertTemplateCustomizerTransformInfoObjectConfig :jm_set_1 "Ljava/lang/String;" 'jm_set_1)



