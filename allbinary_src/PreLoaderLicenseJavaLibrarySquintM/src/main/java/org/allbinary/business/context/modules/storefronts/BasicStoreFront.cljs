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
;; package org.allbinary.business.context.modules.storefronts

(ns BasicStoreFront (:require-macros [JR]))

(JR/register 'BasicStoreFront nil '[BasicStoreFrontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :basketName nil)
  (JR/fdefault this :homeHostName nil)
  (JR/fdefault this :homeHostNamePath nil)
  (JR/fdefault this :hostName nil)
  (JR/fdefault this :hostNamePath nil)
  (JR/fdefault this :testHomeHostName nil)
  (JR/fdefault this :testHomeHostNamePath nil)
  (JR/fdefault this :testHostName nil)
  (JR/fdefault this :testHostNamePath nil)
  (JR/fdefault this :imagePath nil)
  (JR/fdefault this :staticPath nil)
  (JR/fdefault this :categoryPath nil)
  (JR/fdefault this :inventoryControl nil)
  (JR/fdefault this :subStores nil)
  (JR/fdefault this :tagLocation nil)
  (JR/fdefault this :packageLocation nil)
  (JR/fdefault this :ftp nil)
  (JR/fdefault this :ftpPath nil)
  (JR/fdefault this :ftpUserName nil)
  (JR/fdefault this :ftpPassword nil)
  (JR/fdefault this :testFtp nil)
  (JR/fdefault this :testFtpPath nil)
  (JR/fdefault this :testFtpUserName nil)
  (JR/fdefault this :testFtpPassword nil)
  (JR/fdefault this :timeCreated nil)
  (JR/fdefault this :lastModified nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicStoreFront)] (jinit_0 o) o))

    
(defn jinit_1 [this p_storeHashMap]
  (let [ l_storeHashMap (volatile! p_storeHashMap) l_storeFrontData (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_storeFrontData (JR/scall 'StoreFrontData :jm_getInstance_0))
        (JR/fset this :name (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :NAME)))
        (JR/fset this :userName (JR/invoke @l_storeHashMap :jm_get_1 (JR/sget 'UserData "USERNAME")))
        (JR/fset this :basketName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :NAME)))
        (JR/fset this :homeHostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :HOMEHOSTNAME)))
        (JR/fset this :homeHostNamePath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :HOMEHOSTNAMEPATH)))
        (JR/fset this :hostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :HOSTNAME)))
        (JR/fset this :hostNamePath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :HOSTNAMEPATH)))
        (JR/fset this :testHomeHostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTHOMEHOSTNAME)))
        (JR/fset this :testHomeHostNamePath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTHOMEHOSTNAMEPATH)))
        (JR/fset this :testHostName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTHOSTNAME)))
        (JR/fset this :testHostNamePath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTHOSTNAMEPATH)))
        (JR/fset this :imagePath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :IMAGEPATH)))
        (JR/fset this :staticPath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :STATICPATH)))
        (JR/fset this :categoryPath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :CATEGORYPATH)))
        (JR/fset this :inventoryControl (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :INVENTORYCONTROL)))
        (JR/fset this :subStores (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :SUBSTORES)))
        (JR/fset this :tagLocation (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TAGLOCATION)))
        (JR/fset this :packageLocation (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :PACKAGELOCATION)))
        (JR/fset this :ftp (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTP)))
        (JR/fset this :ftpPath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTPPATH)))
        (JR/fset this :ftpUserName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTPUSERNAME)))
        (JR/fset this :ftpPassword (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :FTPPASSWORD)))
        (JR/fset this :testFtp (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTP)))
        (JR/fset this :testFtpPath (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTPPATH)))
        (JR/fset this :testFtpUserName (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTPUSERNAME)))
        (JR/fset this :testFtpPassword (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget @l_storeFrontData :TESTFTPPASSWORD)))
        (JR/fset this :timeCreated (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)))
        (JR/fset this :lastModified (JR/invoke @l_storeHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED))))
  this)

(defn jnew_1 [p_storeHashMap ]
  (let [o (JR/alloc 'BasicStoreFront)] (jinit_1 o p_storeHashMap) o))

    
(defn jm_getTestHtmlPath_0 [this]
  (let []
        (JR/add (JR/scall 'URLGLOBALS :jm_getTestHtmlPath_0) (JR/invoke this :jm_getCurrentHostNamePath_0))))

    
(defn jm_getCurrentHostName_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location nil)
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHostName_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHostName_0))))
        @l_location))

    
(defn jm_getCurrentHostNamePath_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location nil)
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHostNamePath_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHostNamePath_0))))
        @l_location))

    
(defn jm_getCurrentHomeHostName_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location nil)
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHomeHostName_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHomeHostName_0))))
        @l_location))

    
(defn jm_getCurrentHomeHostNamePath_0 [this]
  (let [ l_location (volatile! nil)]
        (vreset! l_location nil)
        (if (JR/scall 'URLGLOBALS :jm_isTestingMode_0)
            (do
            (vreset! l_location (JR/invoke this :jm_getTestHomeHostNamePath_0)))
            (do
            (vreset! l_location (JR/invoke this :jm_getHomeHostNamePath_0))))
        @l_location))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_getBasketName_0 [this]
  (let []
        (JR/fget this :basketName)))

    
(defn jm_getHomeHostName_0 [this]
  (let []
        (JR/fget this :homeHostName)))

    
(defn jm_getHomeHostNamePath_0 [this]
  (let []
        (JR/fget this :homeHostNamePath)))

    
(defn jm_getHostName_0 [this]
  (let []
        (JR/fget this :hostName)))

    
(defn jm_getHostNamePath_0 [this]
  (let []
        (JR/fget this :hostNamePath)))

    
(defn jm_getTestHomeHostName_0 [this]
  (let []
        (JR/fget this :testHomeHostName)))

    
(defn jm_getTestHomeHostNamePath_0 [this]
  (let []
        (JR/fget this :testHomeHostNamePath)))

    
(defn jm_getTestHostName_0 [this]
  (let []
        (JR/fget this :testHostName)))

    
(defn jm_getTestHostNamePath_0 [this]
  (let []
        (JR/fget this :testHostNamePath)))

    
(defn jm_getStaticPath_0 [this]
  (let []
        (JR/fget this :staticPath)))

    
(defn jm_getCategoryPath_0 [this]
  (let []
        (JR/fget this :categoryPath)))

    
(defn jm_getInventoryControl_0 [this]
  (let []
        (JR/fget this :inventoryControl)))

    
(defn jm_getSubStores_0 [this]
  (let [ l_tokenizer (volatile! nil) l_subStoreVector (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_tokenizer (Tokenizer/jnew_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SEMICOLON)))
            (vreset! l_subStoreVector (JR/invoke @l_tokenizer :jm_getTokensFromString_2 (JR/fget this :subStores) (BasicArrayListD/jnew_0)))
            (JR/jreturn @l_subStoreVector))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_getTagLocation_0 [this]
  (let []
        (JR/fget this :tagLocation)))

    
(defn jm_getPackageLocation_0 [this]
  (let []
        (JR/fget this :packageLocation)))

    
(defn jm_getFtp_0 [this]
  (let []
        (JR/fget this :ftp)))

    
(defn jm_getFtpUserName_0 [this]
  (let []
        (JR/fget this :ftpUserName)))

    
(defn jm_getFtpPassword_0 [this]
  (let []
        (JR/fget this :ftpPassword)))

    
(defn jm_getTestFtp_0 [this]
  (let []
        (JR/fget this :testFtp)))

    
(defn jm_getTestFtpUserName_0 [this]
  (let []
        (JR/fget this :testFtpUserName)))

    
(defn jm_getTestFtpPassword_0 [this]
  (let []
        (JR/fget this :testFtpPassword)))

    
(defn jm_getFtpPath_0 [this]
  (let []
        (JR/fget this :ftpPath)))

    
(defn jm_getTestFtpPath_0 [this]
  (let []
        (JR/fget this :testFtpPath)))

    
(defn jm_getTimeCreated_0 [this]
  (let []
        (JR/fget this :timeCreated)))

    
(defn jm_getLastModified_0 [this]
  (let []
        (JR/fget this :lastModified)))



