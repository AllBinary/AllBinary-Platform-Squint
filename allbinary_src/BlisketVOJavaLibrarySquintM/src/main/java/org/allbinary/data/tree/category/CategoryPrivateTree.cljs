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
;; package org.allbinary.data.tree.category

(ns CategoryPrivateTree (:require-macros [JR]))

(JR/register 'CategoryPrivateTree nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :categoryFactoryInterface nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_categoryFactoryInterface]
  (let [ l_categoryFactoryInterface p_categoryFactoryInterface l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this "CategoryPrivateTree(CategoryFactoryInterface categoryFactoryInterface)")))
        (JR/fset this :categoryFactoryInterface l_categoryFactoryInterface))
  this)

(defn jnew_1 [p_categoryFactoryInterface ]
  (let [o (JR/alloc 'CategoryPrivateTree)] (jinit_1 o p_categoryFactoryInterface) o))

    
(defn jm_save_1 [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_document (volatile! nil) l_cryptFileWriter (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Saving Category File: ") (JR/s (JR/invoke l_categoryInterface :jm_getFilePath_0))) this "save()")))
            (vreset! l_document (JR/invoke (CategoryComponent/jnew_1 l_categoryInterface) :jm_toXmlDoc_0))
            (vreset! l_cryptFileWriter (CryptFileWriter/jnew_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ENCRYPTED_EXTENSION)))
            (JR/invoke @l_cryptFileWriter :jm_write_2 (JR/invoke l_categoryInterface :jm_getFilePath_0) @l_document)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "end" this "save()"))))))
(JR/signature 'CategoryPrivateTree :jm_save_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_save_1)

    
(defn jm_delete_1 [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_categoryFile (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (if (JR/invoke l_categoryInterface :jm_isLeaf_0)
                (do
                (vreset! l_categoryFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (JR/invoke l_categoryInterface :jm_getFilePath_0)))
                (if (JR/invoke @l_categoryFile :jm_delete_0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Removed: ") (JR/s (JR/invoke l_categoryInterface :jm_getFilePath_0))) this "delete(CategoryInterface)"))))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Not a leaf unable to remove" this "delete(CategoryInterface)"))))))))
(JR/signature 'CategoryPrivateTree :jm_delete_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_delete_1)



