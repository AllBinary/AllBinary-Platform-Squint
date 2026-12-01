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
;; package org.allbinary.logic.visual.transform.info.dom

(ns TransformInfoPropertiesDocument (:require-macros [JR]))

(JR/register 'TransformInfoPropertiesDocument nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :document nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_filePath]
  (let [ l_filePath (volatile! p_filePath) l_xmlFile (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_xmlFile (JR/scall 'AbFile :jm_createAbFile_1 @l_filePath))
        (JR/fset this :document (JR/scall 'DomDocumentFileHelper :jm_createDocument_1 @l_xmlFile)))
  this)

(defn jnew_1 [p_filePath ]
  (let [o (JR/alloc 'TransformInfoPropertiesDocument)] (jinit_1 o p_filePath) o))

    
(defn jm_toTransformInfoPropertiesHashMap_0 [this]
  (let [ l_transformInfoPropertiesHashMap (volatile! nil) l_transformInfosNode (volatile! nil) l_transformInfosChildNodeList (volatile! nil) l_transformInfoNodeVector (volatile! nil) l_size (volatile! nil) l_node (volatile! nil) l_transformInfoProperties (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_transformInfoPropertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_transformInfosNode (JR/invoke (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :NAME)) :jm_item_1 0))
            (vreset! l_transformInfosChildNodeList (JR/invoke @l_transformInfosNode :jm_getChildNodes_0))
            (vreset! l_transformInfoNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) @l_transformInfosChildNodeList))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Size: ") (JR/s (JR/invoke @l_transformInfoNodeVector :jm_size_0))) this "toTransformInfoPropertiesHashMap()")))
            (vreset! l_size (JR/invoke @l_transformInfoNodeVector :jm_size_0))
            (vreset! l_node nil)
            (vreset! l_transformInfoProperties nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_transformInfoNodeVector :jm_get_1 @l_index))
                (vreset! l_transformInfoProperties (JR/invoke (JR/scall 'TransformInfoPropertiesFactory :jm_getInstance_0) :jm_getInstance_1 @l_node))
                (JR/invoke @l_transformInfoPropertiesHashMap :jm_put_2 (JR/invoke @l_transformInfoProperties :jm_getName_0) @l_transformInfoProperties)))
            (JR/jreturn @l_transformInfoPropertiesHashMap))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "toTransformInfoPropertiesHashMap()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))



