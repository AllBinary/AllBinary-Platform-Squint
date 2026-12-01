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
;; package views.business.context

(ns OverrideObjectConfigRootContextView (:require-macros [JR]))

(JR/register 'OverrideObjectConfigRootContextView 'HttpStoreComponentView '[])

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
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "OverrideObjectRootContextView()"))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'OverrideObjectConfigRootContextView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_view_0 [this]
  (let [ l_rootTransformInfoInterface (volatile! nil) l_stringBuffer (volatile! nil) l_nameStart (volatile! nil) l_overrideObjectConfigDocument (volatile! nil) l_transformFactory (volatile! nil) l_rootComponentInterface (volatile! nil) l_transformTemplateInterface (volatile! nil) l_componentInterface (volatile! nil) l_transformInfoObjectConfigInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))) this "view()")))
            (vreset! l_rootTransformInfoInterface (TransformInfoHttp/jnew_1 (JR/invoke this :jm_getTransformInfoInterface_0)))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
            (vreset! l_nameStart (JR/to-string-of @l_stringBuffer))
            (if (> (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0) :jm_indexOf_1 (JR/sget 'GeneratorTransformInfoData "NAME")) 0)
                (do
                (JR/invoke @l_rootTransformInfoInterface :jm_setName_1 (str (JR/s @l_nameStart) (JR/s (JR/sget 'GeneratorTransformInfoData "NAME")))))
                (if (> (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0) :jm_indexOf_1 (JR/sget 'RootTransformInfoData "NAME")) 0)
                (do
                (JR/invoke @l_rootTransformInfoInterface :jm_setName_1 (str (JR/s @l_nameStart) (JR/s (JR/sget 'RootTransformInfoData "NAME")))))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Override Currently Not Supported")))))
            (vreset! l_overrideObjectConfigDocument (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0) :jm_toXmlDoc_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Retrieved OverrideObjectConfig: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_overrideObjectConfigDocument))) this "view()")))
            (vreset! l_transformFactory (JR/scall 'TransformFactory :jm_getInstance_0))
            (vreset! l_rootComponentInterface (JR/invoke @l_transformFactory :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/invoke @l_rootTransformInfoInterface :jm_getName_0) @l_rootTransformInfoInterface))
            (vreset! l_transformTemplateInterface @l_rootComponentInterface)
            (vreset! l_componentInterface (JR/invoke @l_transformFactory :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/invoke @l_transformTemplateInterface :jm_getName_0) (JR/invoke @l_rootComponentInterface :jm_getTransformInfoInterface_0)))
            (vreset! l_transformInfoObjectConfigInterface (JR/invoke (JR/scall 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) @l_overrideObjectConfigDocument))
            (JR/invoke (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) :jm_setObjectConfigInterface_1 @l_transformInfoObjectConfigInterface)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Set OverrideObjectConfig: ") (JR/s (JR/to-string-of (JR/invoke (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0)))) this "view()")))
            (JR/jreturn (JR/invoke @l_componentInterface :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



